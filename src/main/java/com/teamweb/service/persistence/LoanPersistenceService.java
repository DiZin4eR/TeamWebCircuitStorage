package com.teamweb.service.persistence;

import com.teamweb.domain.Loan;
import com.teamweb.domain.enums.LoanStatus;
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

    public Loan findById(Long id) {
        return loanRepository.findById(id)
                .orElseThrow(() -> new LoanNotFoundException("Loan id is missing"));
    }

    public List<Loan> findByStudent(Long studentId) {
        return loanRepository.findByStudent_Id(studentId);
    }

    public List<Loan> findByStudentAndStatus(Long student, LoanStatus status) {
        return loanRepository.findByStudent_IdAndStatus(student, status);
    }

    public void deleteById(Long id) {
        loanRepository.deleteById(id);
    }


    public List<Loan> search(String query) {
        return loanRepository.search(query);
    }

    public List<Loan> searchByStudent(Long studentId, String query) {
        List<Loan> loans = search(query);
        return loans.stream()
                .filter(loan -> loan.getStudent()
                        .getId()
                        .equals(studentId))
                .toList();
    }
}
