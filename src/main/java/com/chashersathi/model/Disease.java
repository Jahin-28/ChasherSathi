
package com.chashersathi.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Disease {

    private final String diseaseName;
    private final CropType cropType;
    private final List<String> symptoms;
    private final String description;
    private final String damage;
    private final List<String> initialActions;
    private final List<String> prevention;
    private final String expertAdvice;
    private final String source;
    private final boolean demoData;

    public Disease(
            String diseaseName,
            CropType cropType,
            List<String> symptoms,
            String description,
            String damage,
            List<String> initialActions,
            List<String> prevention,
            String expertAdvice,
            String source,
            boolean demoData) {

        if (diseaseName == null || diseaseName.isBlank()) {
            throw new IllegalArgumentException("রোগের নাম দিতে হবে।");
        }

        if (cropType == null) {
            throw new IllegalArgumentException("ফসল নির্বাচন করতে হবে।");
        }

        if (symptoms == null || symptoms.isEmpty()) {
            throw new IllegalArgumentException("রোগের লক্ষণ দিতে হবে।");
        }

        this.diseaseName = diseaseName;
        this.cropType = cropType;
        this.symptoms = new ArrayList<>(symptoms);
        this.description = description;
        this.damage = damage;
        this.initialActions = new ArrayList<>(initialActions);
        this.prevention = new ArrayList<>(prevention);
        this.expertAdvice = expertAdvice;
        this.source = source;
        this.demoData = demoData;
    }

    public Disease(
            String diseaseName,
            CropType cropType,
            List<String> symptoms,
            String source,
            boolean demoData) {

        this(
                diseaseName,
                cropType,
                symptoms,
                "রোগটির বিস্তারিত পরিচিতি এখনো যুক্ত করা হয়নি।",
                "ক্ষতির বিস্তারিত তথ্য এখনো যুক্ত করা হয়নি।",
                Collections.emptyList(),
                Collections.emptyList(),
                "সঠিক পরামর্শের জন্য স্থানীয় কৃষি কর্মকর্তার সঙ্গে যোগাযোগ করুন।",
                source,
                demoData
        );
    }

    public String getDiseaseName() {
        return diseaseName;
    }

    public CropType getCropType() {
        return cropType;
    }

    public List<String> getSymptoms() {
        return Collections.unmodifiableList(symptoms);
    }

    public String getDescription() {
        return description;
    }

    public String getDamage() {
        return damage;
    }

    public List<String> getInitialActions() {
        return Collections.unmodifiableList(initialActions);
    }

    public List<String> getPrevention() {
        return Collections.unmodifiableList(prevention);
    }

    public String getExpertAdvice() {
        return expertAdvice;
    }

    public String getSource() {
        return source;
    }

    public boolean isDemoData() {
        return demoData;
    }
}
