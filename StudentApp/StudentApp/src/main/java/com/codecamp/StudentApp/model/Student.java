package com.codecamp.StudentApp.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "student_info")
@Data
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false, unique = true)
    private String email;

    private String course;

    @Column(nullable = false, unique = true)
    private String phone;   

}
