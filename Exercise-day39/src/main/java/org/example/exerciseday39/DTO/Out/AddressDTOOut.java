package org.example.exerciseday39.DTO.Out;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AddressDTOOut {
    private String area;

    private String street;

    private String buildingNumber;
}
