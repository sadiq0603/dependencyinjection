package com.klef.dependencyinjection;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class App 
{
    public static void main( String[] args )
    {
        System.out.println( "Hello World!" );
        ApplicationContext context = new ClassPathXmlApplicationContext("springbeans.xml");
        
//        Student st1 = context.getBean(Student.class);
        
        student st2 = (student)context.getBean("student");
//        st2.regNo=101;
//        st2.name="Raju";
        
//        st2.setRegNo(102);
//        st2.setName("Ramu");
        
        st2.displayInfo();
        
//        System.out.println(st2.getRegNo());
//        System.out.println(st2.getName());
    }
}