package org.example.exerciseday39.DTO.Out;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class StudentDTOOut {
    private String name;

    private Integer age;

    private String major;

}
