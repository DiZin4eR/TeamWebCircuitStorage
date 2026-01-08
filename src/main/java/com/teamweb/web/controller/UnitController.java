package com.teamweb.web.controller;

import com.teamweb.domain.Unit;
import com.teamweb.domain.enums.Condition;
import com.teamweb.domain.enums.UnitStatus;
import com.teamweb.service.ElementModelPersistenceService;
import com.teamweb.service.UnitPersistenceService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/unit")
@RequiredArgsConstructor
public class UnitController {

    private final UnitPersistenceService unitService;
    private final ElementModelPersistenceService elementModelService;

    @GetMapping("/all")
    public String list(Model model) {
        model.addAttribute("units", unitService.findAll());
        return "unit-view";
    }

    @GetMapping("/new")
    public String form(Model model) {
        model.addAttribute("unit", new Unit());
        model.addAttribute("condition", Condition.values());
        model.addAttribute("status", UnitStatus.values());
        return "unit-form";
    }

    @PostMapping("/save")
    public String save(
            @ModelAttribute @Validated Unit unit,
            BindingResult result,
            Model model
    ) {
        if (result.hasErrors()) {
            model.addAttribute("condition", Condition.values());
            model.addAttribute("status", UnitStatus.values());
            return "unit-form";
        }
        unitService.save(unit);
        return "unit-form";
    }

}
