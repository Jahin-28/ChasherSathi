
package com.chashersathi.service;

import org.springframework.stereotype.Service;

import com.chashersathi.model.DiseaseAssessment;
import com.chashersathi.model.DiseaseMatch;
import com.chashersathi.model.DiseaseRiskLevel;

@Service
public class DiseaseAssessmentService {

    public DiseaseAssessment assess(
            DiseaseMatch diseaseMatch,
            double affectedQuantityKg,
            double pricePerKg,
            double estimatedLossRate,
            double estimatedTreatmentCost) {

        if (diseaseMatch == null) {
            throw new IllegalArgumentException(
                    "রোগ শনাক্তকরণের ফলাফল প্রয়োজন।"
            );
        }

        DiseaseRiskLevel riskLevel;

        int matched = diseaseMatch.getMatchedSymptoms();

        if (matched >= 4) {
            riskLevel = DiseaseRiskLevel.HIGH;
        } else if (matched >= 2) {
            riskLevel = DiseaseRiskLevel.MEDIUM;
        } else {
            riskLevel = DiseaseRiskLevel.LOW;
        }

        return new DiseaseAssessment(
                diseaseMatch,
                riskLevel,
                affectedQuantityKg,
                pricePerKg,
                estimatedLossRate,
                estimatedTreatmentCost
        );
    }
}
