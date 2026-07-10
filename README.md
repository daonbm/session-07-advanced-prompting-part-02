# Write prompt to expose API Endpoint GET /search to get student list by name
I am a Java Developer. I want to create an API Endpoint to search for students by name, located in the StudentController class within the controller layer. The endpoint must meet the following requirements:
Method: GET, returns StudentSearchDto (id, name, score, createdAt), and the input parameter is studentName.
Create the corresponding classes/interfaces in the service and repository layers that are related to the above controller API.

# Write prompt to issue at API Endpoint GET /search to get student list by name
"I am a Java Developer. I am currently writing an API Endpoint to search for students by name and encountered the following error:

Plaintext
java.lang.NullPointerException
at com.re.session07.service.impl.StudentServiceImpl.searchStudentsByName(StudentServiceImpl.java:38)
at com.re.session07.controller.StudentController.searchStudents(StudentController.java:44)
Here is the code for my searchStudents method:

Java
@GetMapping("/search")
public ResponseEntity<List<StudentSearchDto>> searchStudents(
@RequestParam(value = "studentName", required = false, defaultValue = "") String studentName) {

        List<StudentSearchDto> result = studentService.searchStudentsByName(studentName);
        return ResponseEntity.ok(result);
    }
And here is the code for my searchStudentsByName method:

Java
@Override
public List<StudentSearchDto> searchStudentsByName(String studentName) {
List<Student> students = studentRepository.findByNameContainingIgnoreCase(studentName);
throw new NullPointerException();
//        return students.stream()
//                .map(student -> new StudentSearchDto(
//                        student.getId(),
//                        student.getName(),
//                        student.getScore(),
//                        student.getCreatedAt()
//                ))
//                .collect(Collectors.toList());
}
Could you please suggest a solution to fix this error?"

# Write prompt to refactoring code
I am a Java Developer. I want to refactor the following source code to separate the mapping logic into a dedicated Mapper layer:

Java
@Override
public List<StudentSearchDto> searchStudentsByName(String studentName) {
List<Student> students = studentRepository.findByNameContainingIgnoreCase(studentName);
return students.stream()
.map(student -> new StudentSearchDto(
student.getId(),
student.getName(),
student.getScore(),
student.getCreatedAt()
))
.collect(Collectors.toList());
}
Please provide a refactoring solution using a custom Mapper component class

# Write prompt to write Unit Test