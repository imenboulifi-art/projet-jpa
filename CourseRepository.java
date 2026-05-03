package jpa.repositories;

import jpa.entities.Course; // On pointe bien vers jpa.entities
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CourseRepository extends JpaRepository<Course, Integer> {
}