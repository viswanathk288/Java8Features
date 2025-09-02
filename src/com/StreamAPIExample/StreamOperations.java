package com.StreamAPIExample;

import com.LambdaExpressionsExamples.Employee;

import java.util.List;
import java.util.stream.Collectors;

public class StreamOperations {
    public static void main(String[] args)  {
        List<Employee> employees = List.of(new Employee("E101", "Shyam", 1000),
                new Employee("E102", "Krishna", 3500),
                new Employee("E103", "Krishna", 1500)
        );

        //sort the list<employees> based on their salary
       List<Employee>  list= employees.stream().sorted((e1,e2)->e1.getSalary() - e2.getSalary())
                .collect(Collectors.toList());
        //System.out.println(list);



        //list of employess whose salary > 1200

        List<Employee> collect = employees.stream().filter(emp -> emp.getSalary() > 1200)
                .collect(Collectors.toList());
        //System.out.println(collect);

        //list of all employess names whose salary > 1200

        List<String> collect1 = employees.stream().filter(emp -> emp.getSalary() > 1200)
                .map(emp -> emp.getEmpName()).collect(Collectors.toList());
        System.out.println(collect1);


        //reduce method to find sum of integeres or max or min element

        List<Integer> integers = List.of(1, 4, 2, 3, 5, 7);
        Integer i = integers.stream().reduce((i1, i2) -> i1 + i2).get();
       // System.out.println(i);

      int i3= integers.stream().reduce((i1,i2)->i1 > i2 ? i1 : i2).get();
        System.out.println(i3);


    }
}

