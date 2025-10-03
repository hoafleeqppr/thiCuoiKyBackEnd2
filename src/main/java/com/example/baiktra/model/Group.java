package com.example.baiktra.model;

import javax.persistence.*;
import java.util.List;

@Entity
@Table(name = "classes") // tên bảng
public class Group {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int class_id;

    private String name;

    @OneToMany(mappedBy = "clazz", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Employee> employees;

    public Group() {}

    public Group(int class_id, String name) {
        this.class_id = class_id;
        this.name = name;
    }

    public int getClass_id() {
        return class_id;
    }

    public void setClass_id(int class_id) {
        this.class_id = class_id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<Employee> getStudents() {
        return employees;
    }

    public void setStudents(List<Employee> employees) {
        this.employees = employees;
    }
}
