package org.example.exerciseday39.Model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Address {
    @Id
    private Integer id;

    @Column(columnDefinition = "varchar(20)", nullable = false)
    private String area;

    @Column(columnDefinition = "varchar(20)",nullable = false)
    private String street;

    @Column(columnDefinition = "varchar(20)",nullable = false)
    private String buildingNumber;

    @OneToOne
    @MapsId
    @JsonIgnore
    private Teacher teacher;
}
