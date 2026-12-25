package org.streamsPractice.pavan.Day1_5mins_practice;

import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class ForEachDepartmenFindNameOfTheEmployeeWithSecondHighestSalary {
    static void main() {

        List<Employee> employees = List.of(
                new Employee("Asha",   "IT",      85000),
                new Employee("Ravi",   "HR",      52000),
                new Employee("Meena",  "IT",      92000),
                new Employee("Kiran",  "Finance", 70000),
                new Employee("Suresh", "HR",      61000),
                new Employee("Divya",  "Finance", 68000),
                new Employee("Arjun",  "IT",      78000),
                new Employee("Pooja",  "HR",      58000),
                new Employee("Neha",   "Finance", 75000)
        );

        Map<String, String> ans =  employees.stream()
                .collect(Collectors.groupingBy(emp -> emp.dept()))
                        .entrySet()
                                .stream()
                                        .collect(Collectors.toMap(
                                                e -> e.getKey(),
                                                e -> e.getValue().stream()
                                                        .sorted(Comparator.comparingDouble(Employee::salary).reversed())
                                                        .skip(1)
                                                        .findFirst()
                                                        .map(emp -> emp.name())
                                                                .orElse("N/A")));

        System.out.println(ans);
    }
}
