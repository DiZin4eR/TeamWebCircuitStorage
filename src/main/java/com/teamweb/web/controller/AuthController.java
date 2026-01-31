package com.teamweb.web.controller;

import com.teamweb.service.persistence.StudentPersistenceService;
import com.teamweb.web.converters.StudentConverter;
import com.teamweb.web.dto.LoginDTO;
import com.teamweb.web.dto.RegistrationDTO;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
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
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final StudentPersistenceService studentPersistenceService;
    private final StudentConverter converter;

    @GetMapping("/login")
    public String showLoginForm(
            Model model
    ) {
        model.addAttribute("user", new LoginDTO());
        return "login";
    }

    @GetMapping("/registration")
    public String showRegistrationForm(
            Model model
    ) {
        model.addAttribute("user", new RegistrationDTO());
        return "registration";
    }

    @PostMapping("/registration")
    public String doRegistration(
        @Validated @ModelAttribute("user") RegistrationDTO registrationDTO,
        BindingResult result,
        HttpServletRequest request,
        HttpServletResponse response
    ) {
        if (result.hasErrors()) {
            return "registration";
        }

        studentPersistenceService.save(converter.toStudent(registrationDTO));

        return "redirect:/auth/login?registration";
    }
}
