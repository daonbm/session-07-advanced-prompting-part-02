package com.re.session07.repository;

import com.re.session07.entity.Student;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.test.context.ActiveProfiles;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

@ActiveProfiles("test")
@DataJpaTest // Integration Test
public class StudentRepositoryTest {
    @Autowired
    private StudentRepository studentRepository;

    @Test
    @DisplayName("Should return all students list")
    public void  testFindAll_Success() {
        // Given: seed 2 student records into database
        studentRepository.save(new Student(null, "Student 1",
                "s1@gmail.com", 9.0, LocalDate.of(2000, 1, 1)));
        studentRepository.save(new Student(null, "Student 2",
                "s2@gmail.com", 9.5, LocalDate.of(2000, 2, 1)));

        int expect = 2;

        // When: Fetch the complete list of students
        List<Student> actual = studentRepository.findAll();

        // Then: Check student list size (compare expect value with actual value)
        assertEquals(expect, actual.size());
    }
}
