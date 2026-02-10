package hu.nyirszikszi.H2Demo.controller;

import hu.nyirszikszi.H2Demo.model.Student;
import hu.nyirszikszi.H2Demo.service.StudentService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/sudents")
public class StudentController {
    private final StudentService service;

    public StudentController(StudentService service) {
        this.service = service;
    }

    @GetMapping
    public List<Student> all() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public Student byId(@PathVariable Long id) {
        return service.findById(id);
    }


}
