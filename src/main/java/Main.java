//package student;

import student.controller.StudentController;
import student.repository.StudentRepository;
import student.service.StudentService;

public class Main {

    public static void main(String[] args) {

        StudentRepository repository = new StudentRepository();

        StudentService service = new StudentService(repository);

        StudentController controller = new StudentController(service);

        controller.displayStudents();
    }
}
