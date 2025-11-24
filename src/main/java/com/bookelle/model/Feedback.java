package com.bookelle.model;
import jakarta.persistence.*;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@NoArgsConstructor
public class Feedback {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(length = 1000)
    private String content;

    @Min(1)
    @Max(10)
    @Column(nullable = false)
    private int rating;

    @ManyToOne(optional = false)
    private Appointment appointment;

    @ManyToOne(optional = false)
    private Person author;

    @CreationTimestamp
    private LocalDateTime createdAt;
}
