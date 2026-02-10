package com.jsp;

import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class StudentDriver {
    public static void main(String[] args) {
        ConfigurableApplicationContext context = new ClassPathXmlApplicationContext("config.xml");

        Student  student = (Student) context.getBean("student");

        System.out.println(student.getName());
        System.out.println(student.getId());

        context.close();
        System.out.println("container closed");
    }
}
