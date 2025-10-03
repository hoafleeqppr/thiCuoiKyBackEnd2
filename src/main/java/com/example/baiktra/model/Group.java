package com.example.baiktra.model;

import javax.persistence.*;
import java.util.List;

@Entity
@Table(name = "groups") // tên bảng
public class Group {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int group_id;

    private String name;

    @OneToMany(mappedBy = "clazz", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Employee> employees;

    public Group() {}

    public Group(int group_id, String name) {
        this.group_id = group_id;
        this.name = name;
    }

    public int getGroup_id() {
        return group_id;
    }

    public void setGroup_id(int group_id) {
        this.group_id = group_id;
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
