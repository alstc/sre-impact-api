package com.sre.impact.utils;

import com.sre.impact.models.ActionStatus;
import com.sre.impact.models.ComponentLevel;
import com.sre.impact.models.PostmortemAction;

import java.util.*;

public class ImpactCalculator {

    public static Map<String, Object> calculateImpactScore(
            ComponentLevel componentLevel,
            double durationMinutes,
            int customerSegmentCount,
            boolean inPeakWindow,
            boolean inMaintenanceWindow
    ) {
        Map<ComponentLevel, Integer> levelWeights = new HashMap<>();
        levelWeights.put(ComponentLevel.critical, 10);
        levelWeights.put(ComponentLevel.high, 7);
        levelWeights.put(ComponentLevel.medium, 4);
        levelWeights.put(ComponentLevel.low, 1);

        int levelWeight = levelWeights.getOrDefault(componentLevel, 1);

        double baseScore = levelWeight * durationMinutes * Math.max(customerSegmentCount, 1);

        if (inPeakWindow) {
            baseScore *= 1.5;
        }

        if (inMaintenanceWindow) {
            baseScore *= 0.7;
        }

        double score = Math.round(baseScore * 100.0) / 100.0;

        String severity;
        if (score >= 5000) {
            severity = "P0";
        } else if (score >= 2000) {
            severity = "P1";
        } else if (score >= 500) {
            severity = "P2";
        } else if (score >= 100) {
            severity = "P3";
        } else {
            severity = "P4";
        }

        List<String> reasons = new ArrayList<>();
        reasons.add("组件等级权重：" + levelWeight);
        reasons.add("持续时间：" + durationMinutes + " 分钟");
        reasons.add("客户段数量：" + customerSegmentCount);
        if (inPeakWindow) {
            reasons.add("高峰窗口叠加：1.5x");
        }
        if (inMaintenanceWindow) {
            reasons.add("维护窗口衰减：0.7x");
        }

        Map<String, Object> result = new HashMap<>();
        result.put("score", score);
        result.put("severity", severity);
        result.put("reason", String.join("; ", reasons));

        return result;
    }

    public static Map<String, Object> computePostmortemRisk(List<PostmortemAction> actions) {
        Map<String, Object> result = new HashMap<>();
        
        if (actions == null || actions.isEmpty()) {
            result.put("riskLevel", "none");
            result.put("riskScore", 0.0);
            result.put("overdueRatio", 0.0);
            return result;
        }

        long overdueCount = actions.stream()
            .filter(a -> {
                Instant now = Instant.now();
                return a.getDueDate().isBefore(now) && 
                       a.getStatus() != ActionStatus.closed && 
                       a.getStatus() != ActionStatus.cancelled;
            })
            .count();

        int total = actions.size();
        double ratio = (double) overdueCount / total;
        double riskScore = Math.round(ratio * 100.0 * 100.0) / 100.0;

        String riskLevel;
        if (ratio >= 0.5) {
            riskLevel = "high";
        } else if (ratio >= 0.2) {
            riskLevel = "medium";
        } else {
            riskLevel = "low";
        }

        result.put("riskLevel", riskLevel);
        result.put("riskScore", riskScore);
        result.put("overdueRatio", Math.round(ratio * 100.0) / 100.0);

        return result;
    }
}
