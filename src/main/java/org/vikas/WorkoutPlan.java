package org.vikas;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "workout_plan")
public class WorkoutPlan {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String name;
    private String difficulty; // e.g., Beginner, Intermediate, Advanced

    @ManyToOne
    @JoinColumn(name = "trainer_id")
    private Trainer trainer;

    @OneToMany(mappedBy = "workoutPlan", cascade = CascadeType.ALL)
    private List<Member> members;

    // Constructors, Getters and Setters
    public WorkoutPlan() {}

    public WorkoutPlan(String name, String difficulty, Trainer trainer) {
        this.name = name;
        this.difficulty = difficulty;
        this.trainer = trainer;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDifficulty() { return difficulty; }
    public void setDifficulty(String difficulty) { this.difficulty = difficulty; }

    public Trainer getTrainer() { return trainer; }
    public void setTrainer(Trainer trainer) { this.trainer = trainer; }

    public List<Member> getMembers() { return members; }
    public void setMembers(List<Member> members) { this.members = members; }
}
