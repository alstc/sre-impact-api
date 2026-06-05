package com.sre.impact.services;

import com.sre.impact.dtos.ServiceComponentDTO;
import com.sre.impact.models.ComponentDependency;
import com.sre.impact.models.ServiceComponent;
import com.sre.impact.repositories.ComponentDependencyRepository;
import com.sre.impact.repositories.ServiceComponentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;

@Service
@RequiredArgsConstructor
@Transactional
public class ServiceComponentService {

    private final ServiceComponentRepository componentRepository;
    private final ComponentDependencyRepository dependencyRepository;

    @Transactional(readOnly = true)
    public List<ServiceComponent> listComponents(int skip, int limit) {
        return componentRepository.findAll(
            org.springframework.data.domain.PageRequest.of(
                skip / (limit > 0 ? limit : 10), 
                limit > 0 ? limit : 10
            )
        ).getContent();
    }

    @Transactional(readOnly = true)
    public ServiceComponent getComponent(Long id) {
        return componentRepository.findById(id).orElse(null);
    }

    public ServiceComponent create(ServiceComponentDTO dto) {
        ServiceComponent component = ServiceComponent.builder()
            .name(dto.getName())
            .level(dto.getLevel())
            .description(dto.getDescription())
            .owner(dto.getOwner())
            .build();
        
        ServiceComponent saved = componentRepository.save(component);
        
        if (dto.getDependencies() != null) {
            for (Long dependsOnId : dto.getDependencies()) {
                ServiceComponent dependsOn = componentRepository.findById(dependsOnId).orElse(null);
                if (dependsOn != null) {
                    ComponentDependency dependency = ComponentDependency.builder()
                        .component(saved)
                        .dependsOn(dependsOn)
                        .dependencyType("hard")
                        .build();
                    dependencyRepository.save(dependency);
                }
            }
        }
        
        return saved;
    }

    public ServiceComponent update(Long id, ServiceComponentDTO dto) {
        ServiceComponent component = componentRepository.findById(id).orElse(null);
        if (component == null) {
            return null;
        }

        if (dto.getName() != null) {
            component.setName(dto.getName());
        }
        if (dto.getLevel() != null) {
            component.setLevel(dto.getLevel());
        }
        if (dto.getDescription() != null) {
            component.setDescription(dto.getDescription());
        }
        if (dto.getOwner() != null) {
            component.setOwner(dto.getOwner());
        }

        return componentRepository.save(component);
    }

    public boolean delete(Long id) {
        if (!componentRepository.existsById(id)) {
            return false;
        }
        componentRepository.deleteById(id);
        return true;
    }

    @Transactional(readOnly = true)
    public List<Long> getDependencyChain(Long componentId) {
        Set<Long> visited = new HashSet<>();
        List<Long> result = new ArrayList<>();
        collectDependencies(componentId, visited, result);
        return result;
    }

    private void collectDependencies(Long componentId, Set<Long> visited, List<Long> result) {
        if (visited.contains(componentId)) {
            return;
        }
        visited.add(componentId);

        List<Long> dependsOn = dependencyRepository.findDependsOnIdsByComponentId(componentId);
        for (Long depId : dependsOn) {
            collectDependencies(depId, visited, result);
        }
        result.add(componentId);
    }
}
