package student.controller;

import student.model.Student;
import student.service.StudentService;

import java.util.List;

public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    public void displayStudents() {
        List<Student> students = studentService.getAllStudents();

        students.forEach(System.out::println);
    }
}
