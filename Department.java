package jpa.entities;
import jakarta.persistence.*;

@Entity
public class Department {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idDepartment;
    private String name;

    public Department() {}
    public Integer getIdDepartment() { return idDepartment; }
    public void setIdDepartment(Integer id) { this.idDepartment = id; }
    public String getName() { return name; }
    public void setName(String n) { this.name = n; }
}