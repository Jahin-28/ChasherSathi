
package com.chashersathi.model;

// এই Model-এ রোগ শনাক্তকরণের ফলাফল ও সম্ভাব্য ক্ষতির আর্থিক হিসাব রাখা হবে।
public class DiseaseAssessment {

    // যে রোগের সঙ্গে লক্ষণ মিলেছে।
    private final DiseaseMatch diseaseMatch;

    // লক্ষণ অনুযায়ী ঝুঁকির স্তর।
    private final DiseaseRiskLevel riskLevel;

    // আক্রান্ত ফসলের আনুমানিক পরিমাণ (কেজি)।
    private final double affectedQuantityKg;

    // প্রতি কেজি ফসলের আনুমানিক বাজারমূল্য।
    private final double pricePerKg;

    // সম্ভাব্য ক্ষতির হার (শতকরা)।
    private final double estimatedLossRate;

    // চিকিৎসা বা ব্যবস্থাপনার আনুমানিক খরচ।
    private final double estimatedTreatmentCost;

    // Constructor দিয়ে সব তথ্য গ্রহণ করা হচ্ছে।
    public DiseaseAssessment(
            DiseaseMatch diseaseMatch,
            DiseaseRiskLevel riskLevel,
            double affectedQuantityKg,
            double pricePerKg,
            double estimatedLossRate,
            double estimatedTreatmentCost) {

        // প্রয়োজনীয় তথ্য যাচাই করা হচ্ছে।
        if (diseaseMatch == null || riskLevel == null) {
            throw new IllegalArgumentException("রোগের ফলাফল ও ঝুঁকির স্তর প্রয়োজন।");
        }

        if (affectedQuantityKg < 0 || pricePerKg < 0
                || estimatedTreatmentCost < 0) {
            throw new IllegalArgumentException("পরিমাণ ও খরচ ঋণাত্মক হতে পারবে না।");
        }

        if (estimatedLossRate < 0 || estimatedLossRate > 100) {
            throw new IllegalArgumentException("ক্ষতির হার ০ থেকে ১০০ শতাংশের মধ্যে হতে হবে।");
        }

        this.diseaseMatch = diseaseMatch;
        this.riskLevel = riskLevel;
        this.affectedQuantityKg = affectedQuantityKg;
        this.pricePerKg = pricePerKg;
        this.estimatedLossRate = estimatedLossRate;
        this.estimatedTreatmentCost = estimatedTreatmentCost;
    }

    // সম্ভাব্য আর্থিক ক্ষতির পরিমাণ হিসাব করা হচ্ছে।
    public double getEstimatedDamageAmount() {

        // মোট ফসলের বাজারমূল্য × সম্ভাব্য ক্ষতির হার।
        return affectedQuantityKg * pricePerKg
                * (estimatedLossRate / 100.0);
    }

    // সম্ভাব্য ক্ষতি ও ব্যবস্থাপনার খরচের পার্থক্য।
    public double getDamageVsTreatmentDifference() {

        return getEstimatedDamageAmount() - estimatedTreatmentCost;
    }

    // অন্য ক্লাসগুলো যাতে তথ্যগুলো পড়তে পারে, তার জন্য Getter।
    public DiseaseMatch getDiseaseMatch() {
        return diseaseMatch;
    }

    public DiseaseRiskLevel getRiskLevel() {
        return riskLevel;
    }

    public double getAffectedQuantityKg() {
        return affectedQuantityKg;
    }

    public double getPricePerKg() {
        return pricePerKg;
    }

    public double getEstimatedLossRate() {
        return estimatedLossRate;
    }

    public double getEstimatedTreatmentCost() {
        return estimatedTreatmentCost;
    }
}
