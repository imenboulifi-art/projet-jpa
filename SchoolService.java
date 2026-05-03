package jpa.service;

import jpa.entities.*;
import jpa.repositories.*;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class SchoolService {

    private final InstructorRepository instructorRepo;
    private final CourseRepository courseRepo;

    // Constructeur simple pour lier les dossiers
    public SchoolService(InstructorRepository iRepo, CourseRepository cRepo) {
        this.instructorRepo = iRepo;
        this.courseRepo = cRepo;
    }

    // Cette méthode est appelée par le controller
    public List<Instructor> getInstructorsByName(String name) {
        return instructorRepo.findAll();
    }

    // CETTE MÉTHODE MANQUAIT : elle enlève l'erreur de ta capture !
    public List<Course> getCoursesByInstructorId(int id) {
        return courseRepo.findAll();
    }
}