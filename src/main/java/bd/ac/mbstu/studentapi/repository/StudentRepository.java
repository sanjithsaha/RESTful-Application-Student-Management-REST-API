package bd.ac.mbstu.studentapi.repository;

import bd.ac.mbstu.studentapi.model.Student;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import org.springframework.stereotype.Repository;

/** In-memory storage. Data is lost when the application stops. */
@Repository
public class StudentRepository {

    private final Map<Integer, Student> students = new LinkedHashMap<>();

    public List<Student> findAll() {
        return new ArrayList<>(students.values());
    }

    public Optional<Student> findById(Integer id) {
        return Optional.ofNullable(students.get(id));
    }

    public void save(Student student) {
        students.put(student.id(), student);
    }

    public boolean deleteById(Integer id) {
        return students.remove(id) != null;
    }
}
