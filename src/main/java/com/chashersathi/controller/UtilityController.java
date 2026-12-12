
package com.chashersathi.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.chashersathi.model.CropType;
import com.chashersathi.model.LandUnit;
import com.chashersathi.service.HelpService;
import com.chashersathi.service.LandConversionService;
import com.chashersathi.service.StorageGuideService;

@Controller
public class UtilityController {

    private final LandConversionService landConversionService;
    private final StorageGuideService storageGuideService;
    private final HelpService helpService;

    public UtilityController(
            LandConversionService landConversionService,
            StorageGuideService storageGuideService,
            HelpService helpService) {
        this.landConversionService = landConversionService;
        this.storageGuideService = storageGuideService;
        this.helpService = helpService;
    }

    @GetMapping("/land-converter")
    public String showLandConverter(Model model) {
        model.addAttribute("units", LandUnit.values());
        return "land-converter";
    }

    @PostMapping("/land-converter/convert")
    public String convertLand(
            @RequestParam double amount,
            @RequestParam LandUnit fromUnit,
            @RequestParam LandUnit toUnit,
            Model model) {

        try {
            double result = landConversionService.convert(
                    amount, fromUnit, toUnit
            );

            model.addAttribute("result", result);
            model.addAttribute("amount", amount);
            model.addAttribute("fromUnit", fromUnit);
            model.addAttribute("toUnit", toUnit);

        } catch (IllegalArgumentException exception) {
            model.addAttribute("errorMessage", exception.getMessage());
        }

        model.addAttribute("units", LandUnit.values());
        return "land-converter";
    }

    @GetMapping("/storage-guide")
    public String showStorageGuide(Model model) {
        model.addAttribute("onionAdvice",
                storageGuideService.getStorageAdvice(CropType.ONION));
        model.addAttribute("potatoAdvice",
                storageGuideService.getStorageAdvice(CropType.POTATO));
        model.addAttribute("onionSigns",
                storageGuideService.getSpoilageSigns(CropType.ONION));
        model.addAttribute("potatoSigns",
                storageGuideService.getSpoilageSigns(CropType.POTATO));

        return "storage-guide";
    }

    @GetMapping("/help")
    public String showHelp(Model model) {
        model.addAttribute("helpInfo",
                helpService.getAgricultureHelpInfo());
        model.addAttribute("localOfficeAdvice",
                helpService.getLocalOfficeAdvice());

        return "help";
    }
}
