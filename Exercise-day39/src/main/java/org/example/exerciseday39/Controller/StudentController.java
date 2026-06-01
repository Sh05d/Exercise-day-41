package org.example.exerciseday39.Controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.exerciseday39.Api.ApiResponse;
import org.example.exerciseday39.DTO.In.StudentDTOIn;
import org.example.exerciseday39.Service.StudentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/student")
@RequiredArgsConstructor
public class StudentController {
    private final StudentService studentService;

    @GetMapping("/get")
    public ResponseEntity<?> getStudents(){
        return ResponseEntity.status(200).body(studentService.getStudents());
    }

    @PostMapping("/add")
    public ResponseEntity<?> addStudent(@RequestBody @Valid StudentDTOIn studentDTOIn){
        studentService.addStudent(studentDTOIn);
        return ResponseEntity.status(200).body(new ApiResponse("student added"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateStudent(@PathVariable Integer id ,@RequestBody @Valid StudentDTOIn studentDTOIn){
        studentService.updateStudent(id, studentDTOIn);
        return ResponseEntity.status(200).body(new ApiResponse("update added"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteStudent(@PathVariable Integer id){
        studentService.deleteStudent(id);
        return ResponseEntity.status(200).body(new ApiResponse("delete added"));
    }

    @PutMapping("/assign-course/{student_id}/{course_id}")
    public ResponseEntity<?> assignCourseToStudent(@PathVariable Integer student_id, @PathVariable Integer course_id){
        studentService.assignCourseToStudent(student_id, course_id);
        return ResponseEntity.status(200).body(new ApiResponse("course assigned to student successfully"));
    }

    @PutMapping("/change-major/{id}/{major}")
    public ResponseEntity<?> assignCourseToStudent(@PathVariable Integer id, @PathVariable String major){
        studentService.changeMajor(id, major);
        return ResponseEntity.status(200).body(new ApiResponse("major updated successfully"));
    }

    @GetMapping("/student-in-course/{course_id}")
    public ResponseEntity<?> getStudentsByCourseId( @PathVariable Integer course_id){
        return ResponseEntity.status(200).body(studentService.studentsInCourse(course_id));
    }
}
