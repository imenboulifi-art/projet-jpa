package jpa.entities;
import jakarta.persistence.*;

@Entity
public class Instructor {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idInstructor;
    private String name;

    public Instructor() {}
    public Integer getIdInstructor() { return idInstructor; }
    public void setIdInstructor(Integer id) { this.idInstructor = id; }
    public String getName() { return name; }
    public void setName(String n) { this.name = n; }
}