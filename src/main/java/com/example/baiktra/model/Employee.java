package com.example.baiktra.model;

import javax.persistence.*;

@Entity
@Table(name = "employees")
public class Employee {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int employee_id;

    private String name;
    private double theory;
    private double practice;
    private String description;
    private String evaluate;

    // mỗi employee thuộc 1 class
    @ManyToOne
    @JoinColumn(name = "class_id", nullable = false)
    private Group clazz;

    public Employee() {
    }

    public Employee(int employee_id, String name, double theory, double practice, String description, String evaluate, Group clazz) {
        this.employee_id = employee_id;
        this.name = name;
        this.theory = theory;
        this.practice = practice;
        this.description = description;
        this.evaluate = evaluate;
        this.clazz = clazz;
    }

    public int getEmployee_id() {
        return employee_id;
    }

    public void setEmployee_id(int employee_id) {
        this.employee_id = employee_id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getTheory() {
        return theory;
    }

    public void setTheory(double theory) {
        this.theory = theory;
    }

    public double getPractice() {
        return practice;
    }

    public void setPractice(double practice) {
        this.practice = practice;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getEvaluate() {
        return evaluate;
    }

    public void setEvaluate(String evaluate) {
        this.evaluate = evaluate;
    }

    public Group getClazz() {
        return clazz;
    }

    public void setClazz(Group clazz) {
        this.clazz = clazz;
    }
}
