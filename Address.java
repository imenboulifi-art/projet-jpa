package jpa.entities;
import jakarta.persistence.*;

@Entity
public class Address {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idAddress;
    private String street;

    public Address() {}
    public Integer getIdAddress() { return idAddress; }
    public void setIdAddress(Integer id) { this.idAddress = id; }
    public String getStreet() { return street; }
    public void setStreet(String s) { this.street = s; }
}