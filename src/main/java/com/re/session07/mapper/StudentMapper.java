package com.re.session07.mapper;

import com.re.session07.dto.StudentSearchDto;
import com.re.session07.dto.request.StudentRequestDto;
import com.re.session07.dto.response.StudentResponseDto;
import com.re.session07.entity.Student;

import java.util.List;

public interface StudentMapper {
    StudentResponseDto toDto(Student entity);
    Student toEntity(StudentRequestDto dto);
    List<StudentResponseDto> toDtos(List<Student> entities);
    StudentSearchDto toStudentSearchDto(Student student);
}
