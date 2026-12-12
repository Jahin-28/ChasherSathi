
package com.chashersathi.service;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

import org.springframework.stereotype.Service;

import com.chashersathi.model.CropType;
import com.chashersathi.model.Disease;
import com.chashersathi.model.DiseaseMatch;
import com.chashersathi.model.Symptom;

@Service
public class DiseaseDiagnosisService {

    public List<DiseaseMatch> diagnose(
            CropType cropType,
            List<Disease> diseases,
            List<Symptom> selectedSymptoms) {

        if (cropType == null || diseases == null || selectedSymptoms == null) {
            throw new IllegalArgumentException("রোগ শনাক্তকরণের জন্য প্রয়োজনীয় তথ্য দিতে হবে।");
        }

        Set<String> answers = new LinkedHashSet<>();

        for (Symptom symptom : selectedSymptoms) {
            if (symptom != null && symptom.hasAnswer()) {
                answers.add(normalize(symptom.getSelectedAnswer()));
            }
        }

        if (answers.isEmpty()) {
            throw new IllegalArgumentException("অন্তত একটি রোগের লক্ষণ নির্বাচন করুন।");
        }

        List<DiseaseMatch> matches = new ArrayList<>();

        for (Disease disease : diseases) {

            if (disease == null || disease.getCropType() != cropType
                    || disease.getSymptoms() == null
                    || disease.getSymptoms().isEmpty()) {
                continue;
            }

            Set<String> diseaseSymptoms = new HashSet<>();

            for (String symptom : disease.getSymptoms()) {
                diseaseSymptoms.add(normalize(symptom));
            }

            int matchedCount = 0;

            for (String answer : answers) {
                if (matchesSymptom(answer, diseaseSymptoms)) {
                    matchedCount++;
                }
            }

            if (matchedCount > 0) {
                matches.add(new DiseaseMatch(
                        disease,
                        matchedCount,
                        answers.size()
                ));
            }
        }

        matches.sort(
                Comparator.comparingInt(DiseaseMatch::getMatchedSymptoms)
                        .reversed()
                        .thenComparing(match -> match.getDisease().getDiseaseName())
        );

        if (matches.size() > 3) {
            return new ArrayList<>(matches.subList(0, 3));
        }

        return matches;
    }

    private boolean matchesSymptom(String answer, Set<String> diseaseSymptoms) {

        if (diseaseSymptoms.contains(answer)) {
            return true;
        }

        for (String diseaseSymptom : diseaseSymptoms) {
            if (answer.contains(diseaseSymptom)
                    || diseaseSymptom.contains(answer)) {
                return true;
            }

            if (hasCommonMeaning(answer, diseaseSymptom)) {
                return true;
            }
        }

        return false;
    }

    private boolean hasCommonMeaning(String first, String second) {

        String[][] relatedTerms = {
                {"বাদামি দাগ", "বাদামি ক্ষত"},
                {"হলুদ দাগ", "হলুদ অংশ"},
                {"পাতা শুকানো", "পাতার আগা শুকানো", "পাতা শুকিয়ে যাওয়া"},
                {"গোড়ায় পচন", "গোড়ার অংশ পচে যাওয়া"},
                {"শিকড় পচন", "শিকড় নষ্ট হওয়া"},
                {"কালো ছত্রাক", "কালো গুঁড়ার মতো আবরণ"},
                {"সাদা ছত্রাক", "সাদা ছত্রাকের আবরণ"},
                {"কুয়াশা", "আর্দ্র আবহাওয়া"},
                {"গাছ নেতিয়ে পড়া", "গাছ হঠাৎ নেতিয়ে পড়া"},
                {"গোলাকার দাগ", "গোলাকার বলয়ের মতো চিহ্ন"},
                {"পানিভেজা দাগ", "পাতায় পানিভেজা বাদামি দাগ"},
                {"খসখসে দাগ", "আলুর গায়ে খসখসে দাগ"},
                {"শুকনো পচন", "সংরক্ষিত আলুতে শুকনো পচন"}
        };

        for (String[] group : relatedTerms) {
            boolean firstMatches = false;
            boolean secondMatches = false;

            for (String term : group) {
                if (first.contains(term)) {
                    firstMatches = true;
                }

                if (second.contains(term)) {
                    secondMatches = true;
                }
            }

            if (firstMatches && secondMatches) {
                return true;
            }
        }

        return false;
    }

    private String normalize(String value) {
        if (value == null) {
            return "";
        }

        return value.trim()
                .replaceAll("\\s+", " ")
                .replace("ী", "ি");
    }
}
