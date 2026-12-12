
package com.chashersathi.model;

// Enum ব্যবহার করে ফসলের বর্তমান অবস্থার নির্দিষ্ট তালিকা তৈরি করেছি।
// কৃষক এই চারটি অবস্থার মধ্য থেকে নিজের অবস্থাটি নির্বাচন করবেন।
public enum CropStage {

    // ফসল এখনো জমিতে রয়েছে।
    GROWING("ফসল এখনো জমিতে"),

    // ফসল জমি থেকে সংগ্রহ করে ঘরে তোলা হয়েছে।
    HARVESTED("ফসল ঘরে তোলা হয়েছে"),

    // ফসল বর্তমানে সংরক্ষণ করে রাখা হয়েছে।
    STORED("ফসল সংরক্ষণ করা আছে"),

    // কৃষক ফসল বিক্রি করতে চান।
    READY_TO_SELL("ফসল বিক্রি করতে চান");

    // Encapsulation:
    // বাংলা নামটি private রাখায় বাইরে থেকে সরাসরি পরিবর্তন করা যাবে না।
    // final ব্যবহার করায় একবার মান সেট হলে আর পরিবর্তন হবে না।
    private final String banglaName;

    // Constructor:
    // প্রতিটি Enum Constant তৈরির সময় তার বাংলা নাম গ্রহণ করে।
    // যেমন GROWING তৈরি হলে "ফসল এখনো জমিতে" মানটি সেট হবে।
    CropStage(String banglaName) {
        this.banglaName = banglaName;
    }

    // Getter Method:
    // private banglaName-এর মান বাইরে থেকে পড়তে সাহায্য করে।
    // কিন্তু সরাসরি পরিবর্তন করতে দেয় না।
    public String getBanglaName() {
        return banglaName;
    }
}
