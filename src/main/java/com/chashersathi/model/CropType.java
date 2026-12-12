
package com.chashersathi.model;

// Enum হলো Java-র একটি বিশেষ Data Type।
// এখানে কৃষকের জন্য নির্দিষ্ট ফসলের তালিকা তৈরি করেছি।
// ফলে ব্যবহারকারী শুধু পেঁয়াজ অথবা আলু নির্বাচন করতে পারবেন।
public enum CropType {

    // ONION এবং POTATO হলো Enum-এর দুটি নির্দিষ্ট Constant।
    // প্রতিটির সঙ্গে বাংলা নাম সংরক্ষণ করা হয়েছে।
    ONION("পেঁয়াজ"),
    POTATO("আলু");

    // Encapsulation:
    // banglaName-কে private রাখায় Class-এর বাইরে থেকে
    // সরাসরি পরিবর্তন করা যাবে না।
    // final দেওয়ায় একবার মান নির্ধারিত হলে আর পরিবর্তন হবে না।
    private final String banglaName;

    // Constructor:
    // Enum-এর প্রতিটি Constant তৈরি হওয়ার সময়
    // তার বাংলা নাম এখানে গ্রহণ করে।
    // Enum Constructor সাধারণত private থাকে।
    CropType(String banglaName) {
        this.banglaName = banglaName;
    }

    // Getter Method:
    // private banglaName-এর মান বাইরে থেকে পড়ার সুযোগ দেয়।
    // কিন্তু বাইরে থেকে মান পরিবর্তনের সুযোগ দেয় না।
    public String getBanglaName() {
        return banglaName;
    }
}
