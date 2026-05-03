package jpa.repositories;
import jpa.entities.Instructor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface InstructorRepository extends JpaRepository<Instructor, Integer> {
    // Cette méthode est nécessaire pour le Controller
    List<Instructor> findByNameContaining(String name);
}