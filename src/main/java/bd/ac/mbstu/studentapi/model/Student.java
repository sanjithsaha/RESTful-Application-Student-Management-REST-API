package bd.ac.mbstu.studentapi.model;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

/** A student record. Immutable: an update replaces the whole object. */
public record Student(
        @NotNull(message = "id is required")
        @Positive(message = "id must be positive")
        Integer id,

        @NotBlank(message = "name is required")
        @Size(max = 100, message = "name must be at most 100 characters")
        String name,

        @NotBlank(message = "email is required")
        @Email(message = "email must be valid")
        String email,

        @NotBlank(message = "department is required")
        String department,

        @NotBlank(message = "semester is required")
        String semester) {
}
