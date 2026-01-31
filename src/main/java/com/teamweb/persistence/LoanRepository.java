package com.teamweb.persistence;

import com.teamweb.domain.Loan;
import com.teamweb.domain.enums.LoanStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface LoanRepository extends JpaRepository<Loan, Long> {

    List<Loan> findByStudent_Id(Long studentId);

    List<Loan> findByStudent_IdAndStatus(Long studentId, LoanStatus status);

    @Query("""
    SELECT loan FROM Loan loan
    WHERE lower(loan.elementModel.name) LIKE %:query%
       OR lower(loan.elementModel.model) LIKE %:query%
       OR lower(loan.elementModel.category) LIKE %:query%
       OR lower(loan.status) LIKE %:query%
    """)
    List<Loan> search(@Param("query") String query);

    boolean existsByIdAndStudentId(Long loanId, Long id);
}
