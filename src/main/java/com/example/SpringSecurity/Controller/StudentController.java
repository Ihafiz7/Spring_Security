package com.example.SpringSecurity.Controller;

import com.example.SpringSecurity.entity.StudentModel;
import com.example.SpringSecurity.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/stu")
@RequiredArgsConstructor
public class StudentController {
    private final StudentService service;

    @GetMapping
    public List<StudentModel> findAll(){
        return service.getAll();
    }

    @PostMapping
    public StudentModel save(@RequestBody StudentModel stu){
        return service.save(stu);
    }

    @GetMapping(value = "/id/{id}")
    public Optional<StudentModel> getById(@PathVariable Long id){
        return service.getById(id);
    }
}
