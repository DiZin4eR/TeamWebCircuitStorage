package com.teamweb.web.controller;

import com.teamweb.service.persistence.ElementModelPersistenceService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/")
@RequiredArgsConstructor
public class HomeController {

    private final ElementModelPersistenceService elementModelService;

    @GetMapping(value = {"", "/home"})
    public String home(
            Authentication authentication,
            Model model
    ) {
        System.out.println(authentication);

        model.addAttribute("models", elementModelService.findLatest(8));

        return "index";
    }

}
