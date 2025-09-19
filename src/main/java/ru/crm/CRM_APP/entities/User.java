package ru.crm.CRM_APP.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import ru.crm.CRM_APP.dto.teacher.request.TeacherRegistrationRequest;
import ru.crm.CRM_APP.enums.Role;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Table(name = "users")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "user_sequence")
    @SequenceGenerator(name = "user_sequence", sequenceName = "user_sequence", allocationSize = 5)
    private Long id;

    @NotNull
    @Size(min = 3, max = 50)
    @Column(unique = true)
    private String username;
    @Size(min = 5, max = 50)
    private String password;
    @Enumerated(EnumType.STRING)
    private Role role;
    @NotNull
    @Column(name = "first_name")
    private String firstName;
    @NotNull
    @Column(name = "last_name")
    private String lastName;


    public User(TeacherRegistrationRequest teacher) {
        this.username = teacher.username();
        this.password = teacher.password();
        this.role = Role.TEACHER;
        this.firstName = teacher.firstName();
        this.lastName = teacher.lastName();
    }
}
