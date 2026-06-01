package org.example.exerciseday39.Service;

import lombok.RequiredArgsConstructor;
import org.example.exerciseday39.Api.ApiException;
import org.example.exerciseday39.DTO.In.TeacherDTOIn;
import org.example.exerciseday39.DTO.Out.AddressDTOOut;
import org.example.exerciseday39.DTO.Out.CourseDTOOut;
import org.example.exerciseday39.DTO.Out.TeacherDTOOut;
import org.example.exerciseday39.Model.Course;
import org.example.exerciseday39.Model.Teacher;
import org.example.exerciseday39.Repository.TeacherRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TeacherService {
    private final TeacherRepository teacherRepository;
    private final AddressService addressService;
    private final CourseService courseService;

    public List<TeacherDTOOut> getAllTeachers(){
        List<TeacherDTOOut> teacherDTOOuts = new ArrayList<>();
        for(Teacher teacher: teacherRepository.findAll()){
            teacherDTOOuts.add(convertToDTO(teacher));
        }
        return teacherDTOOuts;
    }

    public void addTeacher(TeacherDTOIn teacherDTOIn){
        Teacher teacher = new Teacher();
        teacher.setName(teacherDTOIn.getName());
        teacher.setAge(teacherDTOIn.getAge());
        teacher.setEmail(teacherDTOIn.getEmail());
        teacher.setSalary(teacherDTOIn.getSalary());
        teacherRepository.save(teacher);
    }

    public void updateTeacher(Integer id, TeacherDTOIn teacherDTOIn){
        Teacher oldTeacher = teacherRepository.findTeacherById(id);
        if(oldTeacher == null){
            throw new ApiException("Teacher not found");
        }
        oldTeacher.setName(teacherDTOIn.getName());
        oldTeacher.setAge(teacherDTOIn.getAge());
        oldTeacher.setEmail(teacherDTOIn.getEmail());
        oldTeacher.setSalary(teacherDTOIn.getSalary());
        teacherRepository.save(oldTeacher);
    }

    public void deleteTeacher(Integer id){
        Teacher oldTeacher = teacherRepository.findTeacherById(id);
        if(oldTeacher == null){
            throw new ApiException("Teacher not found");
        }
        teacherRepository.delete(oldTeacher);
    }

    public TeacherDTOOut getTeacherDetails(Integer id){
        Teacher teacher = teacherRepository.findTeacherById(id);
        if(teacher == null){
            throw new ApiException("Teacher not found");
        }
        return convertToDTO(teacher);
    }

    public TeacherDTOOut convertToDTO(Teacher teacher){
        AddressDTOOut address = new AddressDTOOut();
        if(teacher.getAddress()!=null){
            address = addressService.convertToDTO(teacher.getAddress());
        }

        List<CourseDTOOut> courses = new ArrayList<>();
        for(Course course: teacher.getCourses()){
            courses.add(courseService.convertToDTO(course));
        }

        return new TeacherDTOOut(teacher.getId(), teacher.getName(), teacher.getAge(), teacher.getEmail(), teacher.getSalary(),address,courses);
    }
}
