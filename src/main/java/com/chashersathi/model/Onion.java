
package com.chashersathi.model;

// Inheritance:
// extends Crop লেখার মাধ্যমে Onion Class, Crop-এর
// সব accessible বৈশিষ্ট্য ও Method উত্তরাধিকার সূত্রে পেয়েছে।
public class Onion extends Crop {

    // Constructor:
    // Onion Object তৈরি করার সময় Crop-এর Constructor-এ
    // পেঁয়াজের ধরন এবং অন্যান্য তথ্য পাঠানো হচ্ছে।
    public Onion(CropStage cropStage, double quantityKg,
                 double costPerKg) {

        // super() Parent Class-এর Constructor কল করে।
        // এখানে CropType.ONION দিয়ে বোঝানো হচ্ছে এটি পেঁয়াজ।
        super(CropType.ONION, cropStage, quantityKg, costPerKg);
    }

    // Method Overriding:
    // Parent Class Crop-এ getCropNameBangla() Abstract Method ছিল।
    // এখানে Onion Class নিজের মতো করে Method-টি বাস্তবায়ন করেছে।
    @Override
    public String getCropNameBangla() {
        return "পেঁয়াজ";
    }

    // Onion-এর নিজস্ব Method:
    // এটি শুধু Onion Class-এর জন্য প্রযোজ্য।
    public String getStorageAdvice() {
        return "পেঁয়াজ শুকনো ও পর্যাপ্ত বাতাস চলাচল করে এমন স্থানে রাখুন।";
    }
}
