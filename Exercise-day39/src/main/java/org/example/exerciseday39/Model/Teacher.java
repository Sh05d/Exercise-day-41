package org.example.exerciseday39.Model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;

import java.util.Set;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Teacher {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(columnDefinition = "varchar(20)",nullable = false)
    private String name;

    @Column(columnDefinition = "int",nullable = false)
    private Integer age;

    @Column(columnDefinition = "varchar(30)", nullable = false)
    private String email;

    @Column(columnDefinition = "int", nullable = false)
    private Integer salary;

    @OneToOne(mappedBy = "teacher",cascade = CascadeType.ALL, orphanRemoval = true)
    @PrimaryKeyJoinColumn
    private Address address;

    @OneToMany(mappedBy = "teacher",cascade = CascadeType.ALL)
    private Set<Course> courses;
}
