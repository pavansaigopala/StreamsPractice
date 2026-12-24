package org.streamsPractice.pavan.Day1_5mins_practice;

import java.util.*;
import java.util.stream.Collectors;

public class ListEmployeeNamesFromHighestSalaryToLowestForEachDepartment {

    static void main() {
        List<Employee> employees = List.of(
                new Employee("Asha",   "IT",      85000),
                new Employee("Ravi",   "HR",      52000),
                new Employee("Meena",  "IT",      92000),
                new Employee("Kiran",  "Finance", 70000),
                new Employee("Suresh", "HR",      61000),
                new Employee("Divya",  "Finance", 68000)
        );

        Map<String, Optional<Employee>> ans = employees.stream()
                .collect(Collectors.groupingBy(emp -> emp.dept(), LinkedHashMap::new,
                        Collectors.maxBy(Comparator.comparingDouble(emp -> emp.salary()))))
                .entrySet()
                .stream()
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        Map.Entry::getValue,
                        (a,b) -> a,
                        LinkedHashMap::new
                ));

        Map<String, List<String>> namesByDept = employees.stream()
                .sorted(Comparator.comparingDouble(emp -> emp.salary()))
                .collect(Collectors.groupingBy(emp -> emp.dept(), Collectors.mapping(Employee::name, Collectors.toList())));


        System.out.println(namesByDept);

    }
}
