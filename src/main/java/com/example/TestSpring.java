package com.example;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class TestSpring {
    static void main()
    {
        IO.println("---------Using spring---------");
        ApplicationContext context = new ClassPathXmlApplicationContext("abc.xml");
        IO.println("core spring container is ready"+context);
        IO.println("----------constructor injection---------");

        Object o1=context.getBean("x");
        Student ss=(Student)o1;
        IO.println(ss.getName()+ss.getPhone()+" "+ss.getAddress());

        IO.println("---------setter injection-----------");
        Student done=(Student)context.getBean("y");
        IO.println(done.getName()+done.getPhone()+" "+done.getAddress());

    }
}
