package jpa.controller;

import jpa.entities.*;
import jpa.service.SchoolService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

@RestController
public class StudentController {

    private final SchoolService schoolService;

    // Constructeur
    public StudentController(SchoolService service) {
        this.schoolService = service;
    }

    @GetMapping("/profs")
    public List<Instructor> voirLesProfs() {
        return schoolService.getInstructorsByName("tous");
    }

    @GetMapping("/cours")
    public List<Course> voirLesCours() {
        return schoolService.getCoursesByInstructorId(1);
    }
}