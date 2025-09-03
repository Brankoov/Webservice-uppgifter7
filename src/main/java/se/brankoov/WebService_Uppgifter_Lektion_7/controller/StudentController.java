package se.brankoov.WebService_Uppgifter_Lektion_7.controller;

import se.brankoov.WebService_Uppgifter_Lektion_7.model.Student;
import se.brankoov.WebService_Uppgifter_Lektion_7.repository.StudentRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/students")
public class StudentController {
    private final StudentRepository repo;
    public StudentController(StudentRepository repo){ this.repo = repo; }

    @GetMapping public List<Student> all(){ return repo.findAll(); }

    @GetMapping("/{id}")
    public ResponseEntity<Student> byId(@PathVariable Long id){
        Optional<Student> student = repo.findStudentById(id);

        if (student.isPresent()) {
            return ResponseEntity.ok(student.get());
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping
    public ResponseEntity<Student> create(@RequestBody Student s){
        if (repo.findByEmail(s.getEmail()).isPresent()) return ResponseEntity.status(409).build();
        Student saved = repo.save(s);
        return ResponseEntity.created(URI.create("/api/students/"+saved.getId())).body(saved);
    }
}
