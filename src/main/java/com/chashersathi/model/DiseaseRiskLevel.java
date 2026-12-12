
package com.chashersathi.model;

// রোগের লক্ষণ কতটা মিলেছে, তার ভিত্তিতে একটি সাধারণ ঝুঁকির স্তর দেখানো হবে।
// এটি রোগের Probability বা নিশ্চিত রোগ নির্ণয় নয়।
public enum DiseaseRiskLevel {

    // বেশি সংখ্যক লক্ষণ মিললে।
    HIGH("উচ্চ মিল", "RED"),

    // মাঝারি সংখ্যক লক্ষণ মিললে।
    MEDIUM("মাঝারি মিল", "YELLOW"),

    // অল্প সংখ্যক লক্ষণ মিললে।
    LOW("কম মিল", "GREEN");

    // ব্যবহারকারীর জন্য বাংলা নাম।
    private final String banglaName;

    // Frontend-এ রঙ দেখানোর জন্য রঙের নাম।
    private final String colorName;

    // Constructor দিয়ে প্রতিটি স্তরের নাম ও রঙ নির্ধারণ।
    DiseaseRiskLevel(String banglaName, String colorName) {
        this.banglaName = banglaName;
        this.colorName = colorName;
    }

    public String getBanglaName() {
        return banglaName;
    }

    public String getColorName() {
        return colorName;
    }
}
