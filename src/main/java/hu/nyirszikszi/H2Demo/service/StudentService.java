package hu.nyirszikszi.H2Demo.service;

import hu.nyirszikszi.H2Demo.model.Student;
import hu.nyirszikszi.H2Demo.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {
    private final StudentRepository repository;

    public StudentService(StudentRepository repository) {
        this.repository = repository;
    }

    public List<Student> findAll() {
        return repository.findAll();
    }

    public Student findById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Nincs ilyen diák: " + id));
    }

}
