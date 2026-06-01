package org.example.exerciseday39.DTO.In;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class StudentDTOIn {
    @NotEmpty(message = "Name can't be empty")
    private String name;

    @NotNull(message = "Age can't be null")
    private Integer age;

    @NotEmpty(message = "Major can't be empty")
    private String major;
}
