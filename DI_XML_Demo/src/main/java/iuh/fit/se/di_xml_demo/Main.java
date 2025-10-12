package iuh.fit.se.di_xml_demo;

import iuh.fit.se.di_xml_demo.School.Student;
import iuh.fit.se.di_xml_demo.School.Class;
import iuh.fit.se.di_xml_demo.Person.Person;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
public class Main {
    private static ApplicationContext context;
    public static void main(String[] args) {
        context = new ClassPathXmlApplicationContext("beans.xml");
        // VD 1
        Student student1 = context.getBean("student1", Student.class);
        System.out.println(student1);

        // VD 2
        Student student2 = context.getBean("student2", Student.class);
        System.out.println(student2);

        // VD 3
        Student student3 = context.getBean("student3", Student.class);
        System.out.println(student3);

        // VD 4
        Person person1 = context.getBean("person1", Person.class);
        System.out.println("Person: " + person1);

        // VD 5
        Class class2 = context.getBean("class2", Class.class);
        System.out.println("Class: " + class2);
    }
}
