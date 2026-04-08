package com.erp.controller;

import com.erp.model.Student;
import com.erp.repository.StudentRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/students")
public class StudentController {

    private final StudentRepository repo;

    public StudentController(StudentRepository repo) {
        this.repo = repo;
    }

    // ✅ GET all students
    @GetMapping
    public List<Student> getAll() {
        return repo.findAll();
    }

    // ✅ POST (add student)
    @PostMapping
    public Student add(@RequestBody Student student) {
        return repo.save(student);
    }

    // ✅ UPDATE student
    @PutMapping("/{id}")
    public Student update(@PathVariable Long id, @RequestBody Student s) {
        return repo.findById(id).map(existing -> {
            existing.setName(s.getName());
            existing.setEmail(s.getEmail());
            return repo.save(existing);
        }).orElseThrow(() -> new RuntimeException("Student not found with id: " + id));
    }

    // ✅ DELETE student (FIXED VERSION)
    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        if (!repo.existsById(id)) {
            throw new RuntimeException("Student not found with id: " + id);
        }

        repo.deleteById(id);
        return "Student deleted successfully";
    }
}