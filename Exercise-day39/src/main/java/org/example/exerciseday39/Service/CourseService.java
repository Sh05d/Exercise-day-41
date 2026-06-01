package org.example.exerciseday39.Service;

import lombok.RequiredArgsConstructor;
import org.example.exerciseday39.Api.ApiException;
import org.example.exerciseday39.DTO.In.CourseDTOIn;
import org.example.exerciseday39.DTO.Out.CourseDTOOut;
import org.example.exerciseday39.Model.Course;
import org.example.exerciseday39.Model.Teacher;
import org.example.exerciseday39.Repository.CourseRepository;
import org.example.exerciseday39.Repository.TeacherRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CourseService {
    private final CourseRepository courseRepository;
    private final TeacherRepository teacherRepository;

    public List<CourseDTOOut> getAllCourses(){
        List<CourseDTOOut> courseDTOOuts = new ArrayList<>();
        for(Course course: courseRepository.findAll()){
            courseDTOOuts.add(convertToDTO(course));
        }
        return courseDTOOuts;
    }

    public void addCourse(Integer teacherId, CourseDTOIn courseDTOIn){
        Teacher teacher = teacherRepository.findTeacherById(teacherId);
        if(teacher == null){
            throw new ApiException("Teacher not found");
        }
        Course course = new Course();
        course.setName(courseDTOIn.getName());

        course.setTeacher(teacher);
        courseRepository.save(course);
    }

    public void updateCourse(Integer id, CourseDTOIn courseDTOIn){
        Course oldCourse = courseRepository.findCourseById(id);
        if(oldCourse ==  null){
            throw new ApiException("Course not found");
        }
        oldCourse.setName(courseDTOIn.getName());
        courseRepository.save(oldCourse);
    }

    public void deleteCourse(Integer id){
        Course oldCourse = courseRepository.findCourseById(id);
        if(oldCourse ==  null){
            throw new ApiException("Course not found");
        }
        courseRepository.delete(oldCourse);
    }

    public String courseTeacher(Integer id){
        return teacherRepository.findTeacherByCourseId(id).getName();
    }

    public CourseDTOOut convertToDTO(Course course){
        return new CourseDTOOut(course.getId(), course.getName());
    }
}
