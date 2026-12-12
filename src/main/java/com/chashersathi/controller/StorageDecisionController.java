
package com.chashersathi.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.chashersathi.model.CropType;
import com.chashersathi.model.StorageDecisionInput;
import com.chashersathi.model.StorageDecisionResult;
import com.chashersathi.service.StorageDecisionService;

@Controller
public class StorageDecisionController {

    private final StorageDecisionService storageDecisionService;

    public StorageDecisionController(StorageDecisionService storageDecisionService) {
        this.storageDecisionService = storageDecisionService;
    }

    @GetMapping("/storage-decision")
    public String showDecisionPage() {
        return "storage-decision";
    }

    @PostMapping("/storage-decision/calculate")
    public String calculateDecision(
            @RequestParam CropType cropType,
            @RequestParam double quantityKg,
            @RequestParam double costPerKg,
            @RequestParam double currentPricePerKg,
            @RequestParam double futurePricePerKg,
            @RequestParam int storageDays,
            @RequestParam double totalStorageRent,
            @RequestParam double spoilageRate,
            Model model) {

        try {
            StorageDecisionInput input = new StorageDecisionInput(
                    cropType,
                    quantityKg,
                    costPerKg,
                    currentPricePerKg,
                    futurePricePerKg,
                    storageDays,
                    totalStorageRent,
                    spoilageRate
            );

            StorageDecisionResult result = storageDecisionService.calculate(input);

            model.addAttribute("result", result);
            model.addAttribute("selectedCrop", cropType);
            model.addAttribute("quantityKg", quantityKg);
            model.addAttribute("costPerKg", costPerKg);
            model.addAttribute("currentPricePerKg", currentPricePerKg);
            model.addAttribute("futurePricePerKg", futurePricePerKg);
            model.addAttribute("storageDays", storageDays);
            model.addAttribute("totalStorageRent", totalStorageRent);
            model.addAttribute("spoilageRate", spoilageRate);

        } catch (IllegalArgumentException exception) {
            model.addAttribute("errorMessage", exception.getMessage());
        }

        return "storage-decision";
    }
}
