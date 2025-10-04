package com.moayed.springbootapp.repository;

import com.moayed.springbootapp.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student, Long> { }
