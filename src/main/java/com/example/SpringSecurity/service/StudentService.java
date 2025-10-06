package com.example.SpringSecurity.service;

import com.example.SpringSecurity.Repository.StudentRepository;
import com.example.SpringSecurity.entity.StudentModel;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class StudentService {
    private final StudentRepository repository;

    public List<StudentModel> getAll(){
        return repository.findAll();
    }

    public Optional<StudentModel> getById(Long id){
        return repository.findById(id);
    }

    public StudentModel save(StudentModel student){
        return repository.save(student);
    }
}
