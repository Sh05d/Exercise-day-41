package org.example.exerciseday39.DTO.In;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class TeacherDTOIn {
    @NotEmpty(message = "Name can't be empty")
    private String name;

    @NotNull(message = "Age can't be null")
    @Min(value = 22, message = "Age should be equal or more than 22")
    private Integer age;

    @Email
    private String email;

    @Positive
    private Integer salary;
}
