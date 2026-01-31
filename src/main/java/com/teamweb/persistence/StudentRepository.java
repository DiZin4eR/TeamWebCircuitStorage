package com.teamweb.persistence;

import com.teamweb.domain.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {
    Optional<Student> findByIndex(String index);

    @Query("""
    SELECT student FROM Student student
    WHERE lower(student.name) LIKE %:query%
       OR lower(student.surname) LIKE %:query%
       OR lower(student.index) LIKE %:query%
    """)
    List<Student> search(@Param("query") String query);
}
