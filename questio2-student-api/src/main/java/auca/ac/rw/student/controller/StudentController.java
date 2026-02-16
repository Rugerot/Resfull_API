package auca.ac.rw.student.controller;

import auca.ac.rw.student.model.Student;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    private List<Student> students = new ArrayList<>();


    public StudentController() {
        students.add(new Student(1L, "Manzi", "Hodari", "manzi@auca.ac.rw", "Computer Science", 3.8));
        students.add(new Student(2L, "Keza", "Aline", "keza@auca.ac.rw", "Information Technology", 3.2));
        students.add(new Student(3L, "Gatete", "Jean", "gatete@auca.ac.rw", "Computer Science", 3.9));
        students.add(new Student(4L, "Mutesi", "Sarah", "mutesi@auca.ac.rw", "Business", 3.4));
        students.add(new Student(5L, "Kagabo", "Eric", "kagabo@auca.ac.rw", "Networking", 2.8));
    }


    @GetMapping
    public List<Student> getAllStudents() {
        return students;
    }


    @GetMapping("/{studentId}")
    public ResponseEntity<Student> getStudentById(@PathVariable Long studentId) {
        for (Student student : students) {
            if (student.getStudentId().equals(studentId)) {
                return new ResponseEntity<>(student, HttpStatus.OK);
            }
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }


    @GetMapping("/major/{major}")
    public List<Student> getStudentsByMajor(@PathVariable String major) {
        List<Student> results = new ArrayList<>();
        for (Student student : students) {
            if (student.getMajor().equalsIgnoreCase(major)) {
                results.add(student);
            }
        }
        return results;
    }


    @GetMapping("/filter")
    public List<Student> filterByGpa(@RequestParam double gpa) {
        List<Student> results = new ArrayList<>();
        for (Student student : students) {
            if (student.getGpa() >= gpa) {
                results.add(student);
            }
        }
        return results;
    }


    @PostMapping
    public ResponseEntity<Student> registerStudent(@RequestBody Student student) {
        students.add(student);
        return new ResponseEntity<>(student, HttpStatus.CREATED);
    }


    @PutMapping("/{studentId}")
    public ResponseEntity<Student> updateStudent(@PathVariable Long studentId, @RequestBody Student updatedInfo) {
        for (Student student : students) {
            if (student.getStudentId().equals(studentId)) {

                student.setFirstName(updatedInfo.getFirstName());
                student.setLastName(updatedInfo.getLastName());
                student.setMajor(updatedInfo.getMajor());
                student.setGpa(updatedInfo.getGpa());
                return new ResponseEntity<>(student, HttpStatus.OK);
            }
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
}