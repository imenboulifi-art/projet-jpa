package jpa.entities;
import jakarta.persistence.*;

@Entity
public class Student {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idStudent;
    private String name;

    public Student() {}
    public Integer getIdStudent() { return idStudent; }
    public void setIdStudent(Integer id) { this.idStudent = id; }
    public String getName() { return name; }
    public void setName(String n) { this.name = n; }
}