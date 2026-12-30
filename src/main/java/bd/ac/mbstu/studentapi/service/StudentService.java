package bd.ac.mbstu.studentapi.service;

import bd.ac.mbstu.studentapi.exception.BadRequestException;
import bd.ac.mbstu.studentapi.exception.DuplicateStudentException;
import bd.ac.mbstu.studentapi.exception.StudentNotFoundException;
import bd.ac.mbstu.studentapi.model.Student;
import bd.ac.mbstu.studentapi.repository.StudentRepository;
import java.util.List;
import org.springframework.stereotype.Service;

/**
 * Business rules. Methods are synchronized because many requests can arrive at once
 * and "check, then save" must happen as a single step.
 */
@Service
public class StudentService {

    private final StudentRepository repository;

    public StudentService(StudentRepository repository) {
        this.repository = repository;
    }

    public synchronized Student add(Student student) {
        if (repository.findById(student.id()).isPresent()) {
            throw new DuplicateStudentException("Student with id " + student.id() + " already exists");
        }
        checkEmailIsFree(student);
        repository.save(student);
        return student;
    }

    /** Returns all students, or only one department's when a department is given. */
    public synchronized List<Student> findAll(String department) {
        return repository.findAll().stream()
                .filter(s -> department == null || s.department().equalsIgnoreCase(department))
                .toList();
    }

    public synchronized Student findById(Integer id) {
        return repository.findById(id).orElseThrow(() -> new StudentNotFoundException(id));
    }

    public synchronized Student update(Integer id, Student student) {
        findById(id);
        if (!id.equals(student.id())) {
            throw new BadRequestException("id in the body must match id in the URL");
        }
        checkEmailIsFree(student);
        repository.save(student);
        return student;
    }

    public synchronized void delete(Integer id) {
        if (!repository.deleteById(id)) {
            throw new StudentNotFoundException(id);
        }
    }

    private void checkEmailIsFree(Student student) {
        boolean taken = repository.findAll().stream()
                .anyMatch(s -> !s.id().equals(student.id()) && s.email().equalsIgnoreCase(student.email()));
        if (taken) {
            throw new DuplicateStudentException("Email " + student.email() + " is already in use");
        }
    }
}
