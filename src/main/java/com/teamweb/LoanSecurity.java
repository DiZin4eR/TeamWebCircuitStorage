package com.teamweb;

import com.teamweb.domain.Student;
import com.teamweb.persistence.LoanRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class LoanSecurity {

    private final LoanRepository loanRepository;

    public boolean isOwner(Long loanId, Authentication authentication) {
        Student student = (Student) authentication.getPrincipal();
        return loanRepository.existsByIdAndStudentId(loanId, student.getId());
    }

}
