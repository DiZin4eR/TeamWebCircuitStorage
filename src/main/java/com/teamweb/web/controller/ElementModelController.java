package com.teamweb.web.controller;

import com.teamweb.domain.ElementModel;
import com.teamweb.domain.enums.ElementCategory;
import com.teamweb.service.persistence.ElementModelPersistenceService;
import com.teamweb.web.converters.ElementModelConverter;
import com.teamweb.web.dto.ElementModelDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/model")
@RequiredArgsConstructor
public class ElementModelController {

    private final ElementModelPersistenceService elementModelService;
    private final ElementModelConverter converter;

    @GetMapping("/all")
    public String list(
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
        return "models";
    }

    @GetMapping("/new")
    public String form(Model model) {
        model.addAttribute("elementModelDTO", new ElementModelDTO());
        model.addAttribute("categories", ElementCategory.values());
        return "model-form";
    }

    @PostMapping("/save")
    public String save(
            @Validated @ModelAttribute("elementModelDTO") ElementModelDTO elementModelDTO,
            BindingResult result,
            Model model
    ) {
        model.addAttribute("categories", ElementCategory.values());
        if (result.hasErrors()) {
            return "model-form";
        }

        elementModelService.save(converter.toDomain(elementModelDTO));

        return "redirect:/model/new?saved";
    }

    @GetMapping("/{id}/edit")
    public String showEdit(
            @PathVariable Long id,
            Model model
    ) {
        ElementModelDTO edited = converter.toDto(elementModelService.findById(id));
        model.addAttribute("elementModelDTO", edited);
        model.addAttribute("categories", ElementCategory.values());
        return "model-form";
    }

    @PostMapping("/{id}/update")
    public String update(
            @PathVariable Long id,
            @Validated @ModelAttribute("elementModelDTO") ElementModelDTO elementModelDTO,
            BindingResult result,
            Model model
    ) {
        model.addAttribute("categories", ElementCategory.values());
        if (result.hasErrors()) {
            return "model-form";
        }

        try {
            elementModelService.update(elementModelDTO);
        } catch (IllegalArgumentException ex) {
            result.rejectValue(
                    "totalAmount",
                    "invalid.totalAmountЩ",
                    ex.getMessage()
            );
            return "model-form";
        }

        return "redirect:/model/all";
    }

    @GetMapping("/{id}/delete")
    public String delete(
            @PathVariable Long id,
            Model model
    ) {
        elementModelService.deleteById(id);
        return "redirect:/model/all";
    }

}
