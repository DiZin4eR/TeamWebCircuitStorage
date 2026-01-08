package com.teamweb.service;

import com.teamweb.domain.Student;
import com.teamweb.domain.exception.StudentNotFoundException;
import com.teamweb.persistence.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class StudentPersistenceService {

    private final StudentRepository studentRepository;

    public void save(Student student) {
        studentRepository.save(student);
    }

    public Student findById(Long id) {
        return studentRepository
                .findById(id)
                .orElseThrow(() -> new StudentNotFoundException("Student id is missing"));
    }

    public Student findByIndex(String index) {
        return studentRepository
                .findByIndex(index)
                .orElseThrow(() -> new StudentNotFoundException("Student index is missing"));
    }
}
