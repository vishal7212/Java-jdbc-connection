package com.example.student.dal;

import com.example.student.entity.Student;
import jakarta.persistence.EntityManager;
import org.hibernate.Session;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;


@Repository
public class StudentDAL {


    @Autowired
    EntityManager entityManger;

    public void save(Student student) {
        Session session= entityManger.unwrap(Session.class);
        session.save(student);


    }

}
