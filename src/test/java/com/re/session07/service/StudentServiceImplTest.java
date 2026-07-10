package com.re.session07.service;

import com.re.session07.mapper.StudentMapper;
import com.re.session07.dto.response.StudentResponseDto;
import com.re.session07.entity.Student;
import com.re.session07.repository.StudentRepository;
import com.re.session07.service.impl.StudentServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.AssertionsKt.assertNotNull;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class StudentServiceImplTest {

    @Mock
    private StudentRepository studentRepository;

    @Mock
    private StudentMapper studentMapper;

    @InjectMocks
    private StudentServiceImpl studentService;

    private Student studentEntity;
    private StudentResponseDto studentResponseDto;

    @BeforeEach
    void setUp() {
        studentEntity = new Student(1L, "Dao", "dao@gmail.com",
                9.5, LocalDate.of(1990,1,1));
        studentResponseDto = new StudentResponseDto(1L, "Dao",
                "dao@gmail.com", 9.5,
                LocalDate.of(1990,1,1));
    }

    @Test
    @DisplayName("Should return DTO when valid ID is provided")
    void getStudent_ValidId_ReturnDto() {
        when(studentRepository.findById(1L)).thenReturn(Optional.of(studentEntity));
        when(studentMapper.toDto(studentEntity)).thenReturn(studentResponseDto);

        long expect = 1L;
        StudentResponseDto actual = studentService.getStudent(1L);

        assertNotNull(actual);
        assertEquals(expect, actual.getId());
    }
}
