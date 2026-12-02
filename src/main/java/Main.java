//package student;

import config.StudentBeanConfiguration;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import student.controller.StudentController;
import student.repository.StudentRepository;
import student.service.StudentService;

public class Main {

    public static void main(String[] args) {

        ApplicationContext context=new AnnotationConfigApplicationContext(StudentBeanConfiguration.class);
        StudentRepository repository = context.getBean("studentRepository", StudentRepository.class);
        System.out.println(repository);

        StudentService service =context.getBean("studentService",StudentService.class);
        System.out.println(service);

        StudentController controller = context.getBean("studentController", StudentController.class);
        controller.displayStudents();





//        try (ClassPathXmlApplicationContext context = new ClassPathXmlApplicationContext("beans.xml")) {
//
//            StudentController controller = context.getBean("studentController", StudentController.class);
//            controller.displayStudents();
//        }

//        ApplicationContext context = new ClassPathXmlApplicationContext("beans.xml");
//
//        StudentRepository repository = context.getBean("studentRepository", StudentRepository.class);
//        System.out.println(repository);
//        ((ClassPathXmlApplicationContext) context).close();
/*
        Exercise 1

        StudentRepository repository = new StudentRepository();

        StudentService service = new StudentService(repository);

        StudentController controller = new StudentController(service);

        controller.displayStudents();

 */
    }
}
