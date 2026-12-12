
package com.chashersathi.model;

// Inheritance:
// extends Crop ব্যবহার করে Potato Class,
// Parent Class Crop-এর বৈশিষ্ট্য ও Method পেয়েছে।
public class Potato extends Crop {

    // Constructor:
    // Potato Object তৈরির সময় প্রয়োজনীয় তথ্য গ্রহণ করে।
    public Potato(CropStage cropStage, double quantityKg,
                  double costPerKg) {

        // super() দিয়ে Parent Class-এর Constructor কল করছি।
        // CropType.POTATO দিয়ে ফসলের ধরন আলু নির্ধারণ করছি।
        super(CropType.POTATO, cropStage, quantityKg, costPerKg);
    }

    // Method Overriding:
    // Parent Class-এর Abstract Method এখানে বাস্তবায়ন করা হয়েছে।
    @Override
    public String getCropNameBangla() {
        return "আলু";
    }

    // Potato Class-এর নিজস্ব Method:
    // আলু সংরক্ষণের জন্য সাধারণ পরামর্শ প্রদান করে।
    public String getStorageAdvice() {
        return "আলু ঠান্ডা, শুকনো ও অন্ধকার স্থানে উপযুক্ত বায়ু চলাচলের ব্যবস্থা রেখে সংরক্ষণ করুন।";
    }
}
