package com.example.demo.repository;

import com.example.demo.entity.Student;
import org.springframework.data.jpa.repository.jpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface StudentRepo extends jpaRepository<Student, Long> {


    List<Student> findAll();
}
