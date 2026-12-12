
package com.chashersathi.model;

public abstract class Crop {

    private final CropType cropType;
    private CropStage cropStage;
    private double quantityKg;
    private double costPerKg;

    public Crop(CropType cropType, CropStage cropStage,
                double quantityKg, double costPerKg) {

        if (cropType == null || cropStage == null) {
            throw new IllegalArgumentException(
                    "ফসলের ধরন ও অবস্থা নির্বাচন করতে হবে।"
            );
        }

        if (!Double.isFinite(quantityKg) || quantityKg <= 0) {
            throw new IllegalArgumentException(
                    "ফসলের পরিমাণ শূন্যের বেশি হতে হবে।"
            );
        }

        if (!Double.isFinite(costPerKg) || costPerKg < 0) {
            throw new IllegalArgumentException(
                    "প্রতি কেজির খরচ সঠিকভাবে দিতে হবে।"
            );
        }

        this.cropType = cropType;
        this.cropStage = cropStage;
        this.quantityKg = quantityKg;
        this.costPerKg = costPerKg;
    }

    public CropType getCropType() {
        return cropType;
    }

    public CropStage getCropStage() {
        return cropStage;
    }

    public double getQuantityKg() {
        return quantityKg;
    }

    public double getCostPerKg() {
        return costPerKg;
    }

    public void setCropStage(CropStage cropStage) {
        if (cropStage == null) {
            throw new IllegalArgumentException(
                    "ফসলের অবস্থা নির্বাচন করতে হবে।"
            );
        }
        this.cropStage = cropStage;
    }

    public void setQuantityKg(double quantityKg) {
        if (!Double.isFinite(quantityKg) || quantityKg <= 0) {
            throw new IllegalArgumentException(
                    "ফসলের পরিমাণ শূন্যের বেশি হতে হবে।"
            );
        }
        this.quantityKg = quantityKg;
    }

    public void setCostPerKg(double costPerKg) {
        if (!Double.isFinite(costPerKg) || costPerKg < 0) {
            throw new IllegalArgumentException(
                    "প্রতি কেজির খরচ সঠিকভাবে দিতে হবে।"
            );
        }
        this.costPerKg = costPerKg;
    }

    public abstract String getCropNameBangla();
}
