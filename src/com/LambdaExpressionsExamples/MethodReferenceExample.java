package com.LambdaExpressionsExamples;

import java.util.List;
import java.util.function.Consumer;
import java.util.function.Supplier;

class Demo{
    public static void show(Employee emp) {
        System.out.println(emp);
    }
    public static void show2(String msg) {
        System.out.println(msg);
    }
}

public class MethodReferenceExample {
    public static void main(String[] args) {
        List<Employee> employees = List.of(new Employee("E101", "Shyam", 1000000),
                new Employee("E101", "Krishna", 1500000),
                new Employee("E101", "Krishna", 1500000)
                );



        employees.forEach(new Consumer<Employee>() {
            @Override
            public void accept(Employee emp) {
                System.out.println(emp);
            }
        });

        employees.forEach((emp)->{
            System.out.println(emp);
        });

       employees.forEach(System.out::println);


    }
}


