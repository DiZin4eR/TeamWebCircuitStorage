package com.teamweb.web.controller;

import com.teamweb.domain.Loan;
import com.teamweb.domain.Student;
import com.teamweb.service.LoanService;
import com.teamweb.service.persistence.StudentPersistenceService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
@RequestMapping("/profile")
@RequiredArgsConstructor
public class ProfileController {

    private final StudentPersistenceService studentPersistenceService;
    private final LoanService loanService;

    @GetMapping("/me")
    public String ownProfile(
            Authentication authentication,
            Model model
    ) {
        Student student = studentPersistenceService.findByIndex(authentication.getName());
        model.addAttribute("loans", loanService.getStudentActiveLoans(student.getId()));
        model.addAttribute("student", student);
        model.addAttribute("totalLoanedAmount", loanService.getStudentLoanedAmount(student.getId()));
        model.addAttribute("totalLoansAmount", loanService.getStudentLoansAmount(student.getId()));
        model.addAttribute("currentlyModelsLoanedAmount", loanService.getStudentCurrentlyModelsLoanedAmount(student.getId()));
        model.addAttribute("currentlyLoanedAmount", loanService.getStudentCurrentlyLoanedAmount(student.getId()));

        return "profile";

    }

    @GetMapping("/{id}/history")
    public String profileHistory(
            @RequestParam(required = false) String query,
            @PathVariable Long id,
            Model model
    ) {
        List<Loan> loans;

        if (query == null || query.isBlank()) {
            loans = loanService.getStudentLoans(id);
        } else {
            loans = loanService.searchByStudent(id, query);
        }

        model.addAttribute("studentId", id);
        model.addAttribute("loans", loans);
        model.addAttribute("query", query);

        return "history";
    }

    @GetMapping("/{id}/view")
    public String profileView(
            @PathVariable Long id,
            Model model
    ) {
        Student visited = studentPersistenceService.findById(id);

        model.addAttribute("loans", loanService.getStudentActiveLoans(visited.getId()));
        model.addAttribute("student", visited);
        model.addAttribute("totalLoanedAmount", loanService.getStudentLoanedAmount(visited.getId()));
        model.addAttribute("totalLoansAmount", loanService.getStudentLoansAmount(visited.getId()));
        model.addAttribute("currentlyModelsLoanedAmount", loanService.getStudentCurrentlyModelsLoanedAmount(visited.getId()));
        model.addAttribute("currentlyLoanedAmount", loanService.getStudentCurrentlyLoanedAmount(visited.getId()));

        return "profile";
    }

}
