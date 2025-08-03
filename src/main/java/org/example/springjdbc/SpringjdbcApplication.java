package org.example.springjdbc;

import org.example.springjdbc.model.Student;
import org.example.springjdbc.service.StudentService;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import java.util.List;

@SpringBootApplication
public class SpringjdbcApplication {

    public static void main(String[] args) {
       ApplicationContext  context = SpringApplication.run(SpringjdbcApplication.class, args);
       Student s = (Student) context.getBean("student");
       s.setRollNo(10);
       s.setName("Jack");
       s.setMarks(100);

        StudentService service = (StudentService) context.getBean("studentService");

       service.addStudent(s);

       List<Student> students = service.getStudent();
        System.out.println(students);

    }

}
