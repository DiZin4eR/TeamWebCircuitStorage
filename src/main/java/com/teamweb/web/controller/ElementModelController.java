package com.teamweb.web.controller;

import com.teamweb.domain.ElementModel;
import com.teamweb.domain.enums.ElementCategory;
import com.teamweb.domain.enums.PinName;
import com.teamweb.service.ElementModelPersistenceService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/element-model")
@RequiredArgsConstructor
public class ElementModelController {

    private final ElementModelPersistenceService elementModelService;

    @GetMapping("/all")
    public String list(Model model) {
        model.addAttribute("elementModels", elementModelService.findAll());
        return "element-model-view";
    }

    @GetMapping("/new")
    public String form(Model model) {
        model.addAttribute("elementModel", new ElementModel());
        model.addAttribute("categories", ElementCategory.values());
        model.addAttribute("pins", PinName.values());
        return "element-model-form";
    }

    @PostMapping("/save")
    public String save(
            @ModelAttribute @Validated ElementModel elementModel,
            BindingResult bindingResult,
            Model model
    ) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("categories", ElementCategory.values());
            model.addAttribute("pins", PinName.values());
            return "element-model-form";
        }
        elementModelService.save(elementModel);
        return "redirect:/element-model/all";
    }

    @PostMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        elementModelService.deleteById(id);
        return "redirect:/element-model/all";
    }

}
