
package com.chashersathi.service;

import java.util.LinkedHashMap;
import java.util.Map;

import org.springframework.stereotype.Service;

@Service
public class HelpService {

    public Map<String, String> getAgricultureHelpInfo() {

        Map<String, String> helpInfo = new LinkedHashMap<>();

        helpInfo.put("serviceName", "কৃষি কল সেন্টার");
        helpInfo.put("phoneNumber", "16123");
        helpInfo.put("availableTime", "সকাল ৮টা থেকে রাত ৮টা");
        helpInfo.put("weeklySchedule", "শুক্রবার ও শনিবার ছাড়া প্রতিদিন");
        helpInfo.put("callCharge", "প্রতি মিনিটে ২৫ পয়সা (ভ্যাট ও সম্পূরক শুল্ক ছাড়া)");
        helpInfo.put("website", "https://ais.gov.bd/");

        return helpInfo;
    }

    public String getLocalOfficeAdvice() {

        return "আপনার এলাকার উপজেলা কৃষি অফিসে যোগাযোগ করুন। "
                + "স্থানীয় কৃষি কর্মকর্তা ফসলের রোগ, পোকামাকড় ও "
                + "সংরক্ষণ বিষয়ে পরামর্শ দিতে পারবেন।";
    }
}
