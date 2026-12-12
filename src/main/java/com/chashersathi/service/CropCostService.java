
package com.chashersathi.service;

import org.springframework.stereotype.Service;

@Service
public class CropCostService {

    public double calculateCostPerKg(
            double totalCostPerBigha,
            double yieldPerBigha) {

        if (totalCostPerBigha < 0) {
            throw new IllegalArgumentException("মোট উৎপাদন খরচ ঋণাত্মক হতে পারবে না।");
        }

        if (yieldPerBigha <= 0) {
            throw new IllegalArgumentException("প্রতি বিঘার ফলন শূন্যের বেশি হতে হবে।");
        }

        return totalCostPerBigha / yieldPerBigha;
    }

    public double calculateTotalCost(
            double costPerKg,
            double quantityKg) {

        if (costPerKg < 0 || quantityKg < 0) {
            throw new IllegalArgumentException("খরচ ও পরিমাণ ঋণাত্মক হতে পারবে না।");
        }

        return costPerKg * quantityKg;
    }
}

