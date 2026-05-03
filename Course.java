package jpa.entities;
import jakarta.persistence.*;

@Entity
public class Course {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idCourse;
    private String name;

    public Course() {}
    public Integer getIdCourse() { return idCourse; }
    public void setIdCourse(Integer id) { this.idCourse = id; }
    public String getName() { return name; }
    public void setName(String n) { this.name = n; }
}