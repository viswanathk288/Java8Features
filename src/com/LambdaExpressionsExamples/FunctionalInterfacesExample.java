package com.LambdaExpressionsExamples;

import java.util.List;
import java.util.function.*;
import java.util.stream.Collectors;

public class FunctionalInterfacesExample {
    //consumer -> accept() takes single argument and perform some task
    //predicate  -> test() takes single argument and checks some condition and returns true or false
    //function   -> apply () takes 1 arg and performs some operation and returns 1 output
    //bi function  -> takes 2 args and returns 1 output
    //unary operator --> takes 1 arg and returns 1 output which are of same type
    //binary operator -->takes 2 args and returns 1 output and all 3 are of same type
    //use case of Functional interfaces writing STREAM API employees whose salary > 1200


    public static void main(String[] args) {
        List<Employee> employees = List.of(new Employee("E101", "Shyam", 1000),
                new Employee("E102", "Alex", 3500),
                new Employee("E103", "Krishna", 1500)
        );

Consumer<Integer> c1=new Consumer<Integer>() {
    @Override
    public void accept(Integer integer) {
        System.out.println(integer);
    }
};
c1.accept(4);

Consumer<Integer> c2=(integer)->{
    System.out.println(integer);
};
c2.accept(5);

Predicate<Integer> evenOdd = new Predicate<Integer>() {
    @Override
    public boolean test(Integer integer) {
        return integer % 2 ==0;
    }
};

        System.out.println(evenOdd.test(3));

        Predicate<Integer> evenOdd2=(integer)->{
            return integer % 2 ==0;
        };

        System.out.println( evenOdd2.test(4));

        Function<String,String> toUppercase=new Function<String, String>() {
            @Override
            public String apply(String s) {
                return s.toUpperCase();
            }
        };


        System.out.println(toUppercase.apply("hello"));

        Function<String,String> toUppercase2=(s)->{
            return  s.toUpperCase();
        };

        System.out.println( toUppercase2.apply("WORLD"));

        BiFunction<String,String,String> biFunction=new BiFunction<String, String, String>() {
            @Override
            public String apply(String s, String s2) {
                return s+s2;
            }
        };


        System.out.println(  biFunction.apply("HI","HHELLO"));

        UnaryOperator<String> uop=new UnaryOperator<String>() {
            @Override
            public String apply(String s) {
                return s.toUpperCase();
            }
        };
        System.out.println(uop.apply("alex"));

        BinaryOperator<String> biop=new BinaryOperator<String>() {
            @Override
            public String apply(String s, String s2) {
                return s + s2;
            }
        };
        System.out.println(biop.apply("HEllo","WORLD"));

        List<Employee> emplist = employees.stream().filter(emp -> emp.getSalary() > 1200).collect(Collectors.toList());

        System.out.println(emplist);




    }
    }



























