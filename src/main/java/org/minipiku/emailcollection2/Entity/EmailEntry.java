package org.minipiku.emailcollection2.Entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.*;


@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class EmailEntry {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Email(message = "Invalid email format")   // ✅ only valid emails allowed
    @NotBlank(message = "Email is required")
    @Column(nullable = false, unique = true)
    @Pattern(
            regexp = "^[A-Za-z0-9._%+-]+@gmail\\.com$",
            message = "Only Gmail addresses are allowed"
    )
    private String email;
}
