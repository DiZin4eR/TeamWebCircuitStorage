package com.teamweb.web.converters;

import com.teamweb.domain.Student;
import com.teamweb.domain.enums.Role;
import com.teamweb.web.dto.RegistrationDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class StudentConverter {

    private final PasswordEncoder passwordEncoder;

    public Student toStudent(RegistrationDTO student) {
        Student result = new Student();
        result.setIndex(student.getIndex());
        result.setName(student.getName());
        result.setSurname(student.getSurname());
        result.setEmail(student.getEmail());
        result.setPassword(passwordEncoder.encode(student.getPassword()));
        result.setRole(Role.STUDENT);

        return result;
    }

}
