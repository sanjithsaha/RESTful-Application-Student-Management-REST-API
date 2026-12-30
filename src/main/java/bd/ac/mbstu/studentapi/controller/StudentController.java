package bd.ac.mbstu.studentapi.controller;

import bd.ac.mbstu.studentapi.model.Student;
import bd.ac.mbstu.studentapi.service.StudentService;
import jakarta.validation.Valid;
import java.net.URI;
import java.util.List;
import java.util.Map;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    private final StudentService service;

    public StudentController(StudentService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<Student> add(@Valid @RequestBody Student student) {
        Student saved = service.add(student);
        return ResponseEntity.created(URI.create("/api/students/" + saved.id())).body(saved);
    }

    @GetMapping
    public List<Student> getAll(@RequestParam(name = "department", required = false) String department) {
        return service.findAll(department);
    }

    @GetMapping("/{id}")
    public Student getOne(@PathVariable("id") Integer id) {
        return service.findById(id);
    }

    @PutMapping("/{id}")
    public Student update(@PathVariable("id") Integer id, @Valid @RequestBody Student student) {
        return service.update(id, student);
    }

    @DeleteMapping("/{id}")
    public Map<String, String> delete(@PathVariable("id") Integer id) {
        service.delete(id);
        return Map.of("message", "Student with id " + id + " deleted successfully");
    }
}
