
package com.chashersathi.service;

import org.springframework.stereotype.Service;

import com.chashersathi.model.CropType;

@Service
public class StorageGuideService {

    public String getStorageAdvice(CropType cropType) {

        if (cropType == null) {
            throw new IllegalArgumentException("ফসল নির্বাচন করতে হবে।");
        }

        switch (cropType) {
            case ONION:
                return "পেঁয়াজ সংরক্ষণের আগে ভালোভাবে শুকিয়ে নিন। "
                        + "শুকনো, পরিষ্কার ও পর্যাপ্ত বাতাস চলাচল করে এমন স্থানে রাখুন। "
                        + "পচা বা ক্ষতিগ্রস্ত পেঁয়াজ আলাদা করুন।";

            case POTATO:
                return "আলু সংরক্ষণের আগে ক্ষতিগ্রস্ত আলু আলাদা করুন। "
                        + "সংরক্ষণের উপযুক্ত তাপমাত্রা, আলো ও আর্দ্রতা বজায় রাখুন। "
                        + "নিয়মিত পচন ও অঙ্কুরোদ্গম পরীক্ষা করুন।";

            default:
                throw new IllegalArgumentException("এই ফসলের জন্য নির্দেশিকা পাওয়া যায়নি।");
        }
    }

    public String getSpoilageSigns(CropType cropType) {

        if (cropType == null) {
            throw new IllegalArgumentException("ফসল নির্বাচন করতে হবে।");
        }

        switch (cropType) {
            case ONION:
                return "পেঁয়াজ নরম হয়ে যাওয়া, পচা গন্ধ, "
                        + "কালো ছত্রাকের মতো আবরণ এবং গোড়ায় পচন।";

            case POTATO:
                return "আলু নরম হয়ে যাওয়া, পচা গন্ধ, "
                        + "ভেজা বা শুকনো পচন এবং অস্বাভাবিক অঙ্কুর বের হওয়া।";

            default:
                throw new IllegalArgumentException("এই ফসলের তথ্য পাওয়া যায়নি।");
        }
    }
}

