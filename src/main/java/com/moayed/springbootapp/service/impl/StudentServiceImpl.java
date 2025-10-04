package com.moayed.springbootapp.service.impl;

import com.moayed.springbootapp.model.Student;
import com.moayed.springbootapp.repository.StudentRepository;
import com.moayed.springbootapp.service.StudentService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;

@Service
public class StudentServiceImpl implements StudentService {

    private final StudentRepository repo;

    public StudentServiceImpl(StudentRepository repo) {
        this.repo = repo;
    }

    @Override
    public Student create(Student s) { return repo.save(s); }

    @Override
    public Student get(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Student " + id + " not found"));
    }

    @Override
    public List<Student> list() { return repo.findAll(); }

    @Override
    public Student update(Long id, Student patch) {
        Student cur = get(id);
        cur.setName(patch.getName());
        cur.setMajor(patch.getMajor());
        cur.setGrade(patch.getGrade());
        return repo.save(cur);
    }

    @Override
    public void delete(Long id) { repo.deleteById(id); }
}
