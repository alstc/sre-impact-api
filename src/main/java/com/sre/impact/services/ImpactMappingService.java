package com.sre.impact.services;

import com.sre.impact.models.ImpactMapping;
import com.sre.impact.models.ServiceComponent;
import com.sre.impact.repositories.ImpactMappingRepository;
import com.sre.impact.repositories.ServiceComponentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class ImpactMappingService {

    private final ImpactMappingRepository mappingRepository;
    private final ServiceComponentRepository componentRepository;

    @Transactional(readOnly = true)
    public List<ImpactMapping> listByComponent(Long componentId) {
        return mappingRepository.findByComponentId(componentId);
    }

    @Transactional(readOnly = true)
    public ImpactMapping getMapping(Long id) {
        return mappingRepository.findById(id).orElse(null);
    }

    public ImpactMapping create(Long componentId, String customerSegment, String feature, String impactDescription) {
        ServiceComponent component = componentRepository.findById(componentId).orElse(null);
        if (component == null) {
            throw new IllegalArgumentException("Component not found with id: " + componentId);
        }

        ImpactMapping mapping = ImpactMapping.builder()
            .component(component)
            .customerSegment(customerSegment)
            .feature(feature)
            .impactDescription(impactDescription)
            .build();

        return mappingRepository.save(mapping);
    }

    public ImpactMapping update(Long id, String customerSegment, String feature, String impactDescription) {
        ImpactMapping mapping = mappingRepository.findById(id).orElse(null);
        if (mapping == null) {
            return null;
        }

        if (customerSegment != null) {
            mapping.setCustomerSegment(customerSegment);
        }
        if (feature != null) {
            mapping.setFeature(feature);
        }
        if (impactDescription != null) {
            mapping.setImpactDescription(impactDescription);
        }

        return mappingRepository.save(mapping);
    }

    public boolean delete(Long id) {
        if (!mappingRepository.existsById(id)) {
            return false;
        }
        mappingRepository.deleteById(id);
        return true;
    }

    @Transactional(readOnly = true)
    public long countByComponent(Long componentId) {
        return mappingRepository.countByComponentId(componentId);
    }
}
