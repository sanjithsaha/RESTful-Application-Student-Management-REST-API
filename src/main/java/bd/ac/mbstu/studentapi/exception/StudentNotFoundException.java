package bd.ac.mbstu.studentapi.exception;

public class StudentNotFoundException extends RuntimeException {
    public StudentNotFoundException(Integer id) {
        super("Student with id " + id + " not found");
    }
}
