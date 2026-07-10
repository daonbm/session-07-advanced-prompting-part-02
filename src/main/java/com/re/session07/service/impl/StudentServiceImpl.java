package com.re.session07.service.impl;

import com.re.session07.dto.StudentSearchDto;
import com.re.session07.mapper.StudentMapper;
import com.re.session07.dto.request.StudentRequestDto;
import com.re.session07.dto.response.StudentResponseDto;
import com.re.session07.entity.Student;
import com.re.session07.repository.StudentRepository;
import com.re.session07.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class StudentServiceImpl implements StudentService {

    private final StudentRepository studentRepository;
    private final StudentMapper studentMapper;

    @Override
    public List<StudentResponseDto> getStudents() {
        return studentMapper.toDtos(studentRepository.findAll());
    }

    @Override
    public StudentResponseDto getStudent(Long id) {
        return studentRepository.findById(id)
                .map(studentMapper::toDto)
                .orElse(null);
    }

    @Override
    public List<StudentSearchDto> searchStudentsByName(String studentName) {
        List<Student> students = studentRepository.findByNameContainingIgnoreCase(studentName);
//        throw new NullPointerException(); // simulate error for learning prompting fix issue

        // simulate for learning prompt to write API Endpoint
//        return students.stream()
//                .map(student -> new StudentSearchDto(
//                        student.getId(),
//                        student.getName(),
//                        student.getScore(),
//                        student.getCreatedAt()
//                ))
//                .collect(Collectors.toList());

        // simulate for learning prompt to refactoring code
        return students.stream()
                .map(studentMapper::toStudentSearchDto)
                .collect(Collectors.toList());
    }

    @Override
    public StudentResponseDto createStudent(StudentRequestDto dto) {
        boolean emailExists = studentRepository.existsByEmail(dto.getEmail());

        if (emailExists) {
            throw new RuntimeException("The email already exists!");
        }

        Student entity = studentMapper.toEntity(dto);
        Student savedEntity = studentRepository.save(entity);
        return studentMapper.toDto(savedEntity);
    }

    @Override
    public StudentResponseDto updateStudent(Long id, StudentRequestDto dto) {
        Student existingStudent = studentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("No students found to update!"));

        if (!existingStudent.getEmail().equalsIgnoreCase(dto.getEmail())) {
            boolean emailExists = studentRepository.existsByEmail(dto.getEmail());
            if (emailExists) {
                throw new RuntimeException("The new email address is already taken!");
            }
        }

        existingStudent.setName(dto.getName());
        existingStudent.setEmail(dto.getEmail());
        existingStudent.setScore(dto.getScore());

        Student updatedEntity = studentRepository.save(existingStudent);
        return studentMapper.toDto(updatedEntity);
    }

    @Override
    public StudentResponseDto updateScore(Long id, Double newScore) {
        if (newScore < 0) {
            throw new RuntimeException("Error: The score cannot be negative!");
        }
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Not found id: " + id));

        student.setScore(newScore);
        Student updatedStudent = studentRepository.save(student);
        return studentMapper.toDto(updatedStudent);
    }

    @Override
    public void deleteStudent(Long id) {
        if (!studentRepository.existsById(id)) {
            throw new RuntimeException("Not found student to delete!");
        }
        studentRepository.deleteById(id);
    }
}
