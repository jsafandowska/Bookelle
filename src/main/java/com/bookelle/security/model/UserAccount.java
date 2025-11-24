package com.bookelle.security.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import com.bookelle.model.Employee;
import com.bookelle.model.Role;

import java.time.LocalDateTime;

@Entity
@NoArgsConstructor
@Getter
@Setter
@Table(name="user_account", uniqueConstraints=@UniqueConstraint(columnNames="username"))
public class UserAccount {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String username;
    private String password;

    @Enumerated(EnumType.STRING)
    @Column(name = "user_role", nullable = false)
    private Role role;
    @OneToOne
    @JoinColumn(name = "employee_id")
    private Employee employee;

    private int loginAttempts;
    private LocalDateTime firstFailedLoginTime;

    private LocalDateTime lockoutUntil;

    public void incrementLoginAttempts() {
        this.loginAttempts++;
    }

    public void resetLoginAttempts() {
        this.loginAttempts = 0;
    }

    public boolean isLocked() {
        return lockoutUntil != null && lockoutUntil.isAfter(LocalDateTime.now());
    }

    public void lockForDuration(int minutes) {
        this.lockoutUntil = LocalDateTime.now().plusMinutes(minutes);
    }
    public void assignRoleFromPerson() {
        if (employee!= null) {
            role=employee.getRole();
        } else {
            throw new IllegalStateException("Person is not assigned to the user.");
        }
    }
}
