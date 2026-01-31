package com.teamweb.web.controller;

import com.teamweb.domain.ElementModel;
import com.teamweb.service.persistence.ElementModelPersistenceService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
@RequestMapping("/browse")
@RequiredArgsConstructor
public class BrowseController {

    private final ElementModelPersistenceService elementModelService;

    @GetMapping("/all")
    public String browseAll(
            @RequestParam(required = false) String query,
            Model model
    ) {
        List<ElementModel> models;

        if (query == null || query.isBlank()) {
            models = elementModelService.findAll();
        } else {
            models = elementModelService.search(query);
        }

        model.addAttribute("models", models);
        model.addAttribute("query", query);

        return "browse";
    }
}
