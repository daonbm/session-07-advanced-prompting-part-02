package com.re.session07.controller;

//@GetMapping
//public ResponseEntity<List<?>> getStudents() {
//    return ResponseEntity.ok(studentService.getStudents());
//}

import com.re.session07.dto.response.StudentResponseDto;
import com.re.session07.service.StudentService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDate;
import java.util.List;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(StudentController.class)
public class StudentControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private StudentService studentService;

    private StudentResponseDto studentResponseDto;

    @BeforeEach
    void setUp() {
        studentResponseDto = new StudentResponseDto(
            1L, "Dao",
            "dao@gmail.com", 9.5,
            LocalDate.of(1990,1,1));
    }

    @Test
    @DisplayName("GET /api/students - Should return list of students")
    void getStudents_ShouldReturnList() throws Exception {
        when(studentService.getStudents()).thenReturn(List.of(studentResponseDto));

        mockMvc.perform(get("/api/students"))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$[0].email")
                        .value("dao@gmail.com"))
                .andExpect(jsonPath("$.length()")
                        .value(1));
    }
}
