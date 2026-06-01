package org.example.exerciseday39.DTO.Out;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class TeacherDTOOut {
    private Integer teacherId;

    private String name;

    private Integer age;

    private String email;

    private Integer salary;

    private AddressDTOOut TeacherAddress;

    private List<CourseDTOOut> courses;
}
