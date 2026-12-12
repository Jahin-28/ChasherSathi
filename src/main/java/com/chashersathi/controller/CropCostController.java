
package com.chashersathi.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.chashersathi.service.CropCostService;

@Controller
public class CropCostController {

    private final CropCostService cropCostService;

    public CropCostController(CropCostService cropCostService) {
        this.cropCostService = cropCostService;
    }

    @GetMapping("/crop-cost")
    public String showCropCostPage() {
        return "crop-cost";
    }

    @PostMapping("/crop-cost/calculate")
    public String calculateCost(
            @RequestParam double totalCostPerBigha,
            @RequestParam double yieldPerBigha,
            Model model) {

        try {
            double costPerKg = cropCostService.calculateCostPerKg(
                    totalCostPerBigha, yieldPerBigha
            );

            model.addAttribute("costPerKg", costPerKg);
            model.addAttribute("totalCostPerBigha", totalCostPerBigha);
            model.addAttribute("yieldPerBigha", yieldPerBigha);

        } catch (IllegalArgumentException exception) {
            model.addAttribute("errorMessage", exception.getMessage());
        }

        return "crop-cost";
    }
}
