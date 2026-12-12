
package com.chashersathi.model;

// Enum ব্যবহার করে জমির পরিমাপের এককগুলো নির্দিষ্ট করা হয়েছে।
// প্রতিটি এককের জন্য কত ডেসিমেল জমি হয়, সেটিও রাখা হয়েছে।
public enum LandUnit {

    // ১ ডেসিমেল = ১ ডেসিমেল
    DECIMAL("ডেসিমেল", 1.0),

    // প্রচলিত হিসাবে ১ কাঠা প্রায় ১.৬৫ ডেসিমেল।
    KATHA("কাঠা", 1.65),

    // প্রচলিত হিসাবে ১ বিঘা প্রায় ৩৩ ডেসিমেল।
    BIGHA("বিঘা", 33.0),

    // ১ একর = ১০০ ডেসিমেল।
    ACRE("একর", 100.0);

    // এককের বাংলা নাম সংরক্ষণ করবে।
    private final String banglaName;

    // প্রতি এককে কত ডেসিমেল জমি আছে, তা সংরক্ষণ করবে।
    private final double decimalValue;

    // Constructor দিয়ে প্রতিটি এককের নাম ও মান নির্ধারণ করা হচ্ছে।
    LandUnit(String banglaName, double decimalValue) {
        this.banglaName = banglaName;
        this.decimalValue = decimalValue;
    }

    // এককের বাংলা নাম পাওয়ার Getter।
    public String getBanglaName() {
        return banglaName;
    }

    // এককটিকে ডেসিমেলে প্রকাশ করার মান পাওয়া যাবে।
    public double getDecimalValue() {
        return decimalValue;
    }
}
