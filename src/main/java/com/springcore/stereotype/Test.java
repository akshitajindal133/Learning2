package com.springcore.stereotype;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Test {
	public static void main(String[]args) {
		ApplicationContext con = new ClassPathXmlApplicationContext("com/springcore/stereotype/Stereoconfig.xml");
		Student student = con.getBean("Ob",Student.class);
		System.out.println(student);
		System.out.println(student.getAddreses());
		System.out.println(student.getAddreses().getClass().getName());
		Teacher teacher1= con.getBean("teacher",Teacher.class);
		Teacher teacher2= con.getBean("teacher",Teacher.class);
        System.out.println(teacher1.hashCode());
		System.out.println(teacher2.hashCode());
		
	}

}