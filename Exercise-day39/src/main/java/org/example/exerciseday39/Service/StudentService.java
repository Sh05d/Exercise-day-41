package org.example.exerciseday39.Service;

import lombok.RequiredArgsConstructor;
import org.example.exerciseday39.Api.ApiException;
import org.example.exerciseday39.DTO.In.StudentDTOIn;
import org.example.exerciseday39.DTO.Out.CourseDTOOut;
import org.example.exerciseday39.DTO.Out.StudentDTOOut;
import org.example.exerciseday39.Model.Course;
import org.example.exerciseday39.Model.Student;
import org.example.exerciseday39.Repository.CourseRepository;
import org.example.exerciseday39.Repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class StudentService {
    private final StudentRepository studentRepository;
    private final CourseService courseService;
    private final CourseRepository courseRepository;

    public List<StudentDTOOut> getStudents(){
        List<StudentDTOOut> studentDTOOuts = new ArrayList<>();
        for(Student student: studentRepository.findAll()){
            studentDTOOuts.add(convertToDTO(student));
        }
        return studentDTOOuts;
    }

    public void addStudent(StudentDTOIn studentDTOIn){
        Student student = new Student();
        student.setName(studentDTOIn.getName());
        student.setAge(studentDTOIn.getAge());
        student.setMajor(studentDTOIn.getMajor());
        studentRepository.save(student);
    }

    public void updateStudent(Integer id, StudentDTOIn studentDTOIn){
        Student oldStudent = studentRepository.findStudentById(id);
        if(oldStudent == null){
            throw new ApiException("Student not found");
        }
        oldStudent.setName(studentDTOIn.getName());
        oldStudent.setAge(studentDTOIn.getAge());
        oldStudent.setMajor(studentDTOIn.getMajor());
        studentRepository.save(oldStudent);
    }

    public void deleteStudent(Integer id){
        Student oldStudent = studentRepository.findStudentById(id);
        if(oldStudent == null){
            throw new ApiException("Student not found");
        }
        studentRepository.delete(oldStudent);
    }

    public void assignCourseToStudent(Integer student_id, Integer course_id){
        Student student = studentRepository.findStudentById(student_id);
        if(student == null){
            throw new ApiException("Student not found");
        }
        Course course = courseRepository.findCourseById(course_id);
        if(course ==  null){
            throw new ApiException("Course not found");
        }

        student.getCourses().add(course);
        course.getStudents().add(student);

        studentRepository.save(student);
        courseRepository.save(course);
    }

    public void changeMajor(Integer id, String newMajor){
        Student student = studentRepository.findStudentById(id);
        if(student == null){
            throw new ApiException("Student not found");
        }
        student.setMajor(newMajor);
        student.getCourses().clear();
        studentRepository.save(student);
    }

    public List<StudentDTOOut> studentsInCourse(Integer course_id){
        List<StudentDTOOut> studentDTOOuts = new ArrayList<>();
        for(Student student: studentRepository.findStudentByCourseId(course_id)){
            studentDTOOuts.add(convertToDTO(student));
        }
        if (studentDTOOuts.isEmpty()) {
            throw new ApiException("No students found for this course");
        }

        return studentDTOOuts;
    }

    public StudentDTOOut convertToDTO(Student student){
        return new StudentDTOOut(student.getName(),student.getAge(),student.getMajor());
    }
}
