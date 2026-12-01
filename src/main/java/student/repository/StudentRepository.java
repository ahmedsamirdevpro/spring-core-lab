package student.repository;

import student.model.Student;

import java.util.List;

public class StudentRepository {

    public List<Student> findAll() {
        return List.of(
                new Student(1L, "Ahmed"),
                new Student(2L, "Ali"),
                new Student(3L, "Omar")
        );
    }
}
