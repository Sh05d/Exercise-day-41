package org.example.exerciseday39.Controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.exerciseday39.Api.ApiResponse;
import org.example.exerciseday39.DTO.In.CourseDTOIn;
import org.example.exerciseday39.Service.CourseService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/course")
@RequiredArgsConstructor
public class CourseController {
    private final CourseService courseService;

    @GetMapping("/get")
    public ResponseEntity<?> getAllCourses(){
        return ResponseEntity.status(200).body(courseService.getAllCourses());
    }

    @PostMapping("/add/{teacherId}")
    public ResponseEntity<?> addCourse(@PathVariable Integer teacherId, @RequestBody @Valid CourseDTOIn course){
        courseService.addCourse(teacherId, course);
        return ResponseEntity.status(200).body(new ApiResponse("Course added successfully"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateCourse(@PathVariable Integer id,@RequestBody @Valid CourseDTOIn course){
        courseService.updateCourse(id, course);
        return ResponseEntity.status(200).body(new ApiResponse("Course updated successfully"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteCourse(@PathVariable Integer id){
        courseService.deleteCourse(id);
        return ResponseEntity.status(200).body(new ApiResponse("Course deleted successfully"));
    }

    @GetMapping("/teacher-name/{id}")
    public ResponseEntity<?> teacherCourse(@PathVariable Integer id){
        return ResponseEntity.status(200).body(new ApiResponse(courseService.courseTeacher(id)));
    }
}
