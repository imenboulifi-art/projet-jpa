package jpa.entities;
import jakarta.persistence.*;

@Entity
public class School {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idSchool;
    private String name;

    public School() {}
    public Integer getIdSchool() { return idSchool; }
    public void setIdSchool(Integer id) { this.idSchool = id; }
    public String getName() { return name; }
    public void setName(String n) { this.name = n; }
}