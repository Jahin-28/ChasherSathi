
package com.chashersathi.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.chashersathi.model.CropType;
import com.chashersathi.model.Disease;
import com.chashersathi.model.DiseaseMatch;
import com.chashersathi.model.Symptom;
import com.chashersathi.service.DiseaseCatalogService;
import com.chashersathi.service.DiseaseDiagnosisService;

@Controller
public class DiseaseController {

    private final DiseaseDiagnosisService diseaseDiagnosisService;

    public DiseaseController(DiseaseDiagnosisService diseaseDiagnosisService) {
        this.diseaseDiagnosisService = diseaseDiagnosisService;
    }

    @GetMapping("/disease")
    public String showDiseasePage(Model model) {
        model.addAttribute("cropTypes", CropType.values());
        model.addAttribute("selectedSymptoms", List.of());
        model.addAttribute("results", List.of());
        model.addAttribute("diagnosisCompleted", false);
        return "disease";
    }

    @PostMapping("/disease/diagnose")
    public String diagnoseDisease(
            @RequestParam CropType cropType,
            @RequestParam(required = false) List<String> selectedSymptoms,
            Model model) {

        List<String> answers = selectedSymptoms == null
                ? List.of()
                : selectedSymptoms;

        model.addAttribute("cropTypes", CropType.values());
        model.addAttribute("selectedCrop", cropType);
        model.addAttribute("selectedSymptoms", answers);
        model.addAttribute("diagnosisCompleted", true);

        try {
            List<Disease> diseases = DiseaseCatalogService.createDemoDiseases();

            List<Symptom> symptoms = answers.stream()
                    .map(answer -> new Symptom(
                            "GENERAL",
                            "নির্বাচিত লক্ষণ",
                            answer,
                            "এই লক্ষণটি রোগ শনাক্তকরণে সহায়তা করতে পারে।"
                    ))
                    .toList();

            List<DiseaseMatch> results = diseaseDiagnosisService.diagnose(
                    cropType,
                    diseases,
                    symptoms
            );

            model.addAttribute("results", results);
            model.addAttribute("hasResults", !results.isEmpty());

            if (results.isEmpty()) {
                model.addAttribute(
                        "noResultMessage",
                        "নির্বাচিত লক্ষণগুলোর সঙ্গে আমাদের ডেমো তথ্যভান্ডারের কোনো রোগের যথেষ্ট মিল পাওয়া যায়নি।"
                );
            }

        } catch (IllegalArgumentException exception) {
            model.addAttribute("errorMessage", exception.getMessage());
            model.addAttribute("results", List.of());
            model.addAttribute("hasResults", false);
        }

        return "disease";
    }
}
