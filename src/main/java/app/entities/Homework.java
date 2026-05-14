package app.entities;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@EqualsAndHashCode(of = "id")
@ToString(exclude = "student")
@Entity
@Table(name = "homework")
public class Homework {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name="description", nullable=false)
    private String description;

    @Column(name="deadline", nullable=false)
    private LocalDate deadline;

    @Column(name="mark")
    private int mark;

    @ManyToOne
    @JoinColumn(name="student_id")
    private Student student;
}