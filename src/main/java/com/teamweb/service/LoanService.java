package com.teamweb.service;

import com.teamweb.domain.ElementModel;
import com.teamweb.domain.Loan;
import com.teamweb.domain.Student;
import com.teamweb.domain.enums.LoanStatus;
import com.teamweb.service.persistence.ElementModelPersistenceService;
import com.teamweb.service.persistence.LoanPersistenceService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class LoanService {

    private final LoanPersistenceService loanPersistenceService;
    private final ElementModelPersistenceService elementModelService;

    public void addLoan(Long elementModelId, Long amount, Student student) {
        Loan loan = new Loan();

        ElementModel model = elementModelService.findById(elementModelId);

        loan.setElementModel(model);
        loan.setStudent(student);
        loan.setAmount(amount);
        loan.setStatus(LoanStatus.ACTIVE);

        loanPersistenceService.save(loan);

        model.setLoaned(model.getLoaned() + amount);
        model.refreshAvailability();

        elementModelService.save(model);
    }

    @PreAuthorize("@loanSecurity.isOwner(#id, authentication)")
    public void deleteLoan(Long id) {
        Loan loan = loanPersistenceService.findById(id);

        ElementModel model = loan.getElementModel();

        model.setLoaned(model.getLoaned() - loan.getAmount());
        model.refreshAvailability();

        elementModelService.save(model);

        loan.setStatus(LoanStatus.RETURNED);

        loanPersistenceService.save(loan);
    }

    public List<Loan> getStudentLoans(Long studentId) {
        return loanPersistenceService.findByStudent(studentId);
    }

    public List<Loan> getStudentActiveLoans(Long studentId) {
        return loanPersistenceService.findByStudentAndStatus(studentId, LoanStatus.ACTIVE);
    }

    public List<Loan> getStudentLoansByStatus(Long studentId, LoanStatus status) {
        return loanPersistenceService.findByStudentAndStatus(studentId, status);
    }

    public Long getStudentLoanedAmount(Long studentId) {
        return loanPersistenceService.findByStudent(studentId)
                .stream()
                .mapToLong(Loan::getAmount)
                .sum();
    }

    public Long getStudentLoansAmount(Long studentId) {
        return loanPersistenceService.findByStudent(studentId)
                .stream()
                .count();
    }

    public Long getStudentCurrentlyModelsLoanedAmount(Long studentId) {
        return loanPersistenceService.findByStudentAndStatus(studentId, LoanStatus.ACTIVE)
                .stream()
                .map(loan -> loan.getElementModel().getId())
                .distinct()
                .count();
    }

    public Long getStudentCurrentlyLoanedAmount(Long studentId) {
        return loanPersistenceService.findByStudentAndStatus(studentId, LoanStatus.ACTIVE)
                .stream()
                .mapToLong(Loan::getAmount)
                .sum();
    }

    public List<Loan> search(String query) {
        return loanPersistenceService.search(query);
    }

    public List<Loan> searchByStudent(Long studentId, String query) {
        return loanPersistenceService.searchByStudent(studentId, query);
    }
}
