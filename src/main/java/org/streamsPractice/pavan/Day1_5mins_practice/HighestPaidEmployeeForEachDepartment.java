package org.streamsPractice.pavan.Day1_5mins_practice;

import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class HighestPaidEmployeeForEachDepartment {

    static void main() {

        record Employee(String name, String dept, double salary) {}

        List<Employee> employees = List.of(
                new Employee("Asha",   "IT",      85000),
                new Employee("Ravi",   "HR",      52000),
                new Employee("Meena",  "IT",      92000),
                new Employee("Kiran",  "Finance", 70000),
                new Employee("Suresh", "HR",      61000),
                new Employee("Divya",  "Finance", 68000)
        );

        // group by department
        // take each department list - then filter only employee with highest salary
        // take only name of the employee rather every detail
        // therefore we get department with name of the employee who has highest salary

        Map<String, String> topEarners = employees.stream()
                    .collect(Collectors.groupingBy(emp -> emp.dept(), LinkedHashMap::new,
                            Collectors.collectingAndThen(Collectors.maxBy(Comparator.comparingDouble(Employee::salary)),
                                    opt -> opt.get().name())));

        System.out.println(topEarners);

    }
}
