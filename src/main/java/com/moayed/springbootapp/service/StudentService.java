package com.moayed.springbootapp.service;

import com.moayed.springbootapp.model.Student;
import java.util.List;

public interface StudentService {
    Student create(Student s);
    Student get(Long id);
    List<Student> list();
    Student update(Long id, Student patch);
    void delete(Long id);
}
