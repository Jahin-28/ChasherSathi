
package com.chashersathi.service;

import org.springframework.stereotype.Service;

import com.chashersathi.model.StorageDecisionInput;
import com.chashersathi.model.StorageDecisionResult;

@Service
public class StorageDecisionService implements CalculationService<StorageDecisionInput, StorageDecisionResult> {

    @Override
    public StorageDecisionResult calculate(StorageDecisionInput input) {

        if (input == null) {
            throw new IllegalArgumentException("হিসাবের জন্য প্রয়োজনীয় তথ্য দিতে হবে।");
        }

        double quantity = input.getQuantityKg();
        double costPerKg = input.getCostPerKg();
        double currentPrice = input.getCurrentPricePerKg();
        double futurePrice = input.getFuturePricePerKg();
        double storageRent = input.getTotalStorageRent();
        double spoilageRate = input.getSpoilageRate() / 100.0;

        int storageDays = input.getStorageDays();

        double totalProductionCost = quantity * costPerKg;

        double sellNowRevenue = quantity * currentPrice;

        double sellNowProfit = sellNowRevenue - totalProductionCost;

        double spoiledQuantity = quantity * spoilageRate;

        double saleableQuantity = quantity - spoiledQuantity;

        double storedRevenue = saleableQuantity * futurePrice;

        double opportunityCost = 0.0;

        double storedNetProfit = storedRevenue
                - totalProductionCost
                - storageRent
                - opportunityCost;

        double extraProfit = storedNetProfit - sellNowProfit;

        double averageDailyExtraProfit = extraProfit / storageDays;

        double breakEvenFuturePrice = (
                sellNowRevenue + storageRent + opportunityCost
        ) / saleableQuantity;

        double lowerScenarioExtraProfit = calculateScenarioExtraProfit(
                futurePrice * 0.90,
                saleableQuantity,
                totalProductionCost,
                storageRent,
                opportunityCost,
                sellNowProfit
        );

        double expectedScenarioExtraProfit = calculateScenarioExtraProfit(
                futurePrice,
                saleableQuantity,
                totalProductionCost,
                storageRent,
                opportunityCost,
                sellNowProfit
        );

        double higherScenarioExtraProfit = calculateScenarioExtraProfit(
                futurePrice * 1.10,
                saleableQuantity,
                totalProductionCost,
                storageRent,
                opportunityCost,
                sellNowProfit
        );

        String decisionMessage;
        String decisionExplanation;

        if (extraProfit > 0) {
            decisionMessage = "সংরক্ষণ করলে সম্ভাব্য লাভ বেশি";

            decisionExplanation = "আপনার দেওয়া সম্ভাব্য ভবিষ্যৎ দামে সংরক্ষণ করে বিক্রি করলে এখনই বিক্রির তুলনায় আনুমানিক "
                    + String.format("%.2f", extraProfit)
                    + " টাকা বেশি পাওয়া যেতে পারে। তবে ভবিষ্যৎ বাজারদর নিশ্চিত নয়।";
        } else if (extraProfit < 0) {
            decisionMessage = "এখন বিক্রি করা তুলনামূলক ভালো";

            decisionExplanation = "আপনার দেওয়া সম্ভাব্য ভবিষ্যৎ দামে সংরক্ষণ করলে এখনই বিক্রির তুলনায় আনুমানিক "
                    + String.format("%.2f", Math.abs(extraProfit))
                    + " টাকা কম পাওয়া যেতে পারে।";
        } else {
            decisionMessage = "দুই সিদ্ধান্তের সম্ভাব্য লাভ সমান";

            decisionExplanation = "আপনার দেওয়া তথ্য অনুযায়ী এখন বিক্রি ও সংরক্ষণ করে বিক্রি—দুই ক্ষেত্রেই সম্ভাব্য লাভ সমান।";
        }

        decisionExplanation += " এই হিসাবের মধ্যে মূলধন আটকে থাকার খরচ ধরা হয়নি।";

        return new StorageDecisionResult(
                totalProductionCost,
                sellNowRevenue,
                sellNowProfit,
                saleableQuantity,
                spoiledQuantity,
                storedRevenue,
                storageRent,
                opportunityCost,
                storedNetProfit,
                extraProfit,
                averageDailyExtraProfit,
                breakEvenFuturePrice,
                decisionMessage,
                decisionExplanation,
                lowerScenarioExtraProfit,
                expectedScenarioExtraProfit,
                higherScenarioExtraProfit
        );
    }

    private double calculateScenarioExtraProfit(
            double scenarioPrice,
            double saleableQuantity,
            double productionCost,
            double storageRent,
            double opportunityCost,
            double sellNowProfit) {

        double scenarioRevenue = scenarioPrice * saleableQuantity;

        double scenarioStoredProfit = scenarioRevenue
                - productionCost
                - storageRent
                - opportunityCost;

        return scenarioStoredProfit - sellNowProfit;
    }
}
