package com.teamweb.service;

import com.teamweb.domain.Loan;
import com.teamweb.domain.Student;
import com.teamweb.domain.Unit;
import com.teamweb.domain.exception.LoanNotFoundException;
import com.teamweb.persistence.LoanRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class LoanPersistenceService {

    private final LoanRepository loanRepository;

    public void save(Loan loan) {
        loanRepository.save(loan);
    }

    public void update(Loan loan) {
        Loan updated = findById(loan.getId());

        updated.setStatus(loan.getStatus());
        updated.setUnit(loan.getUnit());
        updated.setStudent(loan.getStudent());
        updated.setStatus(loan.getStatus());
        updated.setExpectedReturnDate(loan.getExpectedReturnDate());
        updated.setActualReturnDate(loan.getActualReturnDate());
        updated.setNotes(loan.getNotes());

        save(updated);
    }

    public Loan findById(Long id) {
        return loanRepository
                .findById(id)
                .orElseThrow(() -> new LoanNotFoundException("Loan id is missing"));
    }

    public List<Loan> findAll() {
        return loanRepository.findAll();
    }

    public List<Loan> findByStudent(Student student) {
        return loanRepository
                .findAll().stream()
                .filter(loan -> loan.getStudent()
                        .equals(student)
                ).toList();
    }

    public List<Loan> findByUnit(Unit unit) {
        return loanRepository
                .findAll().stream()
                .filter(loan -> loan.getUnit()
                        .equals(unit)
                ).toList();
    }
}
