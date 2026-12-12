
package com.chashersathi.model;

public class StorageDecisionInput {

    private final CropType cropType;
    private final double quantityKg;
    private final double costPerKg;
    private final double currentPricePerKg;
    private final double futurePricePerKg;
    private final int storageDays;
    private final double totalStorageRent;
    private final double spoilageRate;

    public StorageDecisionInput(
            CropType cropType,
            double quantityKg,
            double costPerKg,
            double currentPricePerKg,
            double futurePricePerKg,
            int storageDays,
            double totalStorageRent,
            double spoilageRate) {

        if (cropType == null) {
            throw new IllegalArgumentException("ফসল নির্বাচন করতে হবে।");
        }

        if (!Double.isFinite(quantityKg) || quantityKg <= 0) {
            throw new IllegalArgumentException("ফসলের পরিমাণ শূন্যের বেশি হতে হবে।");
        }

        if (!Double.isFinite(costPerKg) || costPerKg < 0) {
            throw new IllegalArgumentException("উৎপাদন খরচ ঋণাত্মক হতে পারবে না।");
        }

        if (!Double.isFinite(currentPricePerKg) || currentPricePerKg <= 0) {
            throw new IllegalArgumentException("বর্তমান বাজারদর শূন্যের বেশি হতে হবে।");
        }

        if (!Double.isFinite(futurePricePerKg) || futurePricePerKg <= 0) {
            throw new IllegalArgumentException("ভবিষ্যৎ সম্ভাব্য দাম শূন্যের বেশি হতে হবে।");
        }

        if (storageDays <= 0) {
            throw new IllegalArgumentException("সংরক্ষণের দিন শূন্যের বেশি হতে হবে।");
        }

        if (!Double.isFinite(totalStorageRent) || totalStorageRent < 0) {
            throw new IllegalArgumentException("সংরক্ষণ ভাড়া ঋণাত্মক হতে পারবে না।");
        }

        if (!Double.isFinite(spoilageRate) || spoilageRate < 0 || spoilageRate >= 100) {
            throw new IllegalArgumentException("নষ্ট হওয়ার হার ০ থেকে ১০০ শতাংশের কম হতে হবে।");
        }

        this.cropType = cropType;
        this.quantityKg = quantityKg;
        this.costPerKg = costPerKg;
        this.currentPricePerKg = currentPricePerKg;
        this.futurePricePerKg = futurePricePerKg;
        this.storageDays = storageDays;
        this.totalStorageRent = totalStorageRent;
        this.spoilageRate = spoilageRate;
    }

    public CropType getCropType() {
        return cropType;
    }

    public double getQuantityKg() {
        return quantityKg;
    }

    public double getCostPerKg() {
        return costPerKg;
    }

    public double getCurrentPricePerKg() {
        return currentPricePerKg;
    }

    public double getFuturePricePerKg() {
        return futurePricePerKg;
    }

    public int getStorageDays() {
        return storageDays;
    }

    public double getTotalStorageRent() {
        return totalStorageRent;
    }

    public double getSpoilageRate() {
        return spoilageRate;
    }
}
