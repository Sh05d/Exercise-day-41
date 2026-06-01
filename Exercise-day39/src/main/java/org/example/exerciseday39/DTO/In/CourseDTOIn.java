package org.example.exerciseday39.DTO.In;

import jakarta.validation.constraints.NotEmpty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CourseDTOIn {
    @NotEmpty(message = "Name can't be empty")
    private String name;

}
