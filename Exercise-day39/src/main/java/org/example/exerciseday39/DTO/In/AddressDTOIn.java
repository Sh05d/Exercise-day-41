package org.example.exerciseday39.DTO.In;

import jakarta.validation.constraints.NotEmpty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AddressDTOIn {
    @NotEmpty(message = "Area can't be empty")
    private String area;

    @NotEmpty(message = "Street can't be empty")
    private String street;

    @NotEmpty(message = "Building number can't be empty")
    private String buildingNumber;
}
