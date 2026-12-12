
package com.chashersathi.model;

public class StorageDecisionResult {

    private final double totalProductionCost;
    private final double sellNowRevenue;
    private final double sellNowProfit;
    private final double saleableQuantity;
    private final double spoiledQuantity;
    private final double storedRevenue;
    private final double storageRent;
    private final double opportunityCost;
    private final double storedNetProfit;
    private final double extraProfit;
    private final double averageDailyExtraProfit;
    private final double breakEvenFuturePrice;
    private final String decisionMessage;
    private final String decisionExplanation;
    private final double lowerScenarioExtraProfit;
    private final double expectedScenarioExtraProfit;
    private final double higherScenarioExtraProfit;

    public StorageDecisionResult(
            double totalProductionCost,
            double sellNowRevenue,
            double sellNowProfit,
            double saleableQuantity,
            double spoiledQuantity,
            double storedRevenue,
            double storageRent,
            double opportunityCost,
            double storedNetProfit,
            double extraProfit,
            double averageDailyExtraProfit,
            double breakEvenFuturePrice,
            String decisionMessage,
            String decisionExplanation,
            double lowerScenarioExtraProfit,
            double expectedScenarioExtraProfit,
            double higherScenarioExtraProfit) {

        this.totalProductionCost = totalProductionCost;
        this.sellNowRevenue = sellNowRevenue;
        this.sellNowProfit = sellNowProfit;
        this.saleableQuantity = saleableQuantity;
        this.spoiledQuantity = spoiledQuantity;
        this.storedRevenue = storedRevenue;
        this.storageRent = storageRent;
        this.opportunityCost = opportunityCost;
        this.storedNetProfit = storedNetProfit;
        this.extraProfit = extraProfit;
        this.averageDailyExtraProfit = averageDailyExtraProfit;
        this.breakEvenFuturePrice = breakEvenFuturePrice;
        this.decisionMessage = decisionMessage;
        this.decisionExplanation = decisionExplanation;
        this.lowerScenarioExtraProfit = lowerScenarioExtraProfit;
        this.expectedScenarioExtraProfit = expectedScenarioExtraProfit;
        this.higherScenarioExtraProfit = higherScenarioExtraProfit;
    }

    public double getTotalProductionCost() {
        return totalProductionCost;
    }

    public double getSellNowRevenue() {
        return sellNowRevenue;
    }

    public double getSellNowProfit() {
        return sellNowProfit;
    }

    public double getSaleableQuantity() {
        return saleableQuantity;
    }

    public double getSpoiledQuantity() {
        return spoiledQuantity;
    }

    public double getStoredRevenue() {
        return storedRevenue;
    }

    public double getStorageRent() {
        return storageRent;
    }

    public double getOpportunityCost() {
        return opportunityCost;
    }

    public double getStoredNetProfit() {
        return storedNetProfit;
    }

    public double getExtraProfit() {
        return extraProfit;
    }

    public double getAverageDailyExtraProfit() {
        return averageDailyExtraProfit;
    }

    public double getBreakEvenFuturePrice() {
        return breakEvenFuturePrice;
    }

    public String getDecisionMessage() {
        return decisionMessage;
    }

    public String getDecisionExplanation() {
        return decisionExplanation;
    }

    public double getLowerScenarioExtraProfit() {
        return lowerScenarioExtraProfit;
    }

    public double getExpectedScenarioExtraProfit() {
        return expectedScenarioExtraProfit;
    }

    public double getHigherScenarioExtraProfit() {
        return higherScenarioExtraProfit;
    }
}
