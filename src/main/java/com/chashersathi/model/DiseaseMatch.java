
package com.chashersathi.model;

public class DiseaseMatch {

    private final Disease disease;
    private final int matchedSymptoms;
    private final int totalSymptoms;

    public DiseaseMatch(Disease disease, int matchedSymptoms,
                        int totalSymptoms) {

        if (disease == null) {
            throw new IllegalArgumentException(
                    "রোগের তথ্য খালি রাখা যাবে না।"
            );
        }

        if (matchedSymptoms < 0 || totalSymptoms <= 0
                || matchedSymptoms > totalSymptoms) {
            throw new IllegalArgumentException(
                    "লক্ষণ মিলের সংখ্যা সঠিক নয়।"
            );
        }

        this.disease = disease;
        this.matchedSymptoms = matchedSymptoms;
        this.totalSymptoms = totalSymptoms;
    }

    public Disease getDisease() {
        return disease;
    }

    public int getMatchedSymptoms() {
        return matchedSymptoms;
    }

    public int getTotalSymptoms() {
        return totalSymptoms;
    }

    public double getMatchPercentage() {
        return (matchedSymptoms * 100.0) / totalSymptoms;
    }

    public String getMatchSummary() {
        return totalSymptoms + "টি লক্ষণের মধ্যে "
                + matchedSymptoms + "টি লক্ষণ মিলেছে।";
    }
}
