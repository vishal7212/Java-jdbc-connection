package com.example.student.entity;
import jakarta.persistence.*;

@Entity
@Table(name="student")
public class Student {

    public Student(String name, String standard) {
        this.name = name;
        this.standard = standard;
    }


    @Id
    @Column
    @GeneratedValue(strategy=GenerationType.AUTO)
    private int id;

    @Column
    private String name;

    @Column
    private String standard;



    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }
    public String getStandard() {
        return standard;
    }
    public void setName(String name) {
        this.name = name;
    };
    public void setStandard(String standard) {
        this.standard = standard;
    }
}
