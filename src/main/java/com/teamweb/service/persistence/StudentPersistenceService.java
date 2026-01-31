package com.teamweb.service.persistence;

import com.teamweb.domain.Student;
import com.teamweb.persistence.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class StudentPersistenceService {

    private final StudentRepository studentRepository;

    public void save(Student student) {
        studentRepository.save(student);
    }

    public Student findByIndex(String index) {
        return studentRepository
                .findByIndex(index)
                .orElseThrow(() -> new UsernameNotFoundException("Student index is missing"));
    }

    public Student findById(Long id) {
        return studentRepository
                .findById(id)
                .orElseThrow(() -> new UsernameNotFoundException("Student id is missing"));
    }

    public List<Student> findAll() {
        return studentRepository.findAll();
    }

    public List<Student> search(String query) {
        return studentRepository.search(query.toLowerCase());
    }
}
