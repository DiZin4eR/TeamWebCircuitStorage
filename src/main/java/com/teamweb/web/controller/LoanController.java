package com.teamweb.web.controller;

import com.teamweb.domain.Student;
import com.teamweb.service.LoanService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/loan")
@EnableMethodSecurity
@RequiredArgsConstructor
public class LoanController {

    private final LoanService loanService;

    @PostMapping("/add")
    public String addLoan(
            @RequestParam Long modelId,
            @RequestParam Long amount,
            @AuthenticationPrincipal Student student
    ) {
        loanService.addLoan(modelId, amount, student);

        return "redirect:/browse/all";
    }

    @GetMapping("/{id}/delete")
    public String deleteLoan(
            @PathVariable Long id
    ) {
        loanService.deleteLoan(id);
        return "redirect:/profile/me";
    }
}
