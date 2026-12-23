package org.streamsPractice.pavan.Day1_5mins_practice;

import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import org.streamsPractice.pavan.Day1_5mins_practice.Employee;

public class AverageSalaryOfEachDepartmentThenSortTheDepartmentsFromHighestAverageToLowest {

    static void main() {
        List<Employee> employees = List.of(
                new Employee("Asha",   "IT",      85000),
                new Employee("Ravi",   "HR",      52000),
                new Employee("Meena",  "IT",      92000),
                new Employee("Kiran",  "Finance", 70000),
                new Employee("Suresh", "HR",      61000),
                new Employee("Divya",  "Finance", 68000)
        );

        Map<String, Double> ans =  employees.stream()
                .collect(Collectors.groupingBy(emp -> emp.dept(),
                                Collectors.averagingDouble(emp -> emp.salary())))
                        .entrySet()
                        .stream()
                .sorted(Map.Entry.comparingByValue(Comparator.reverseOrder()))
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        Map.Entry::getValue,
                        (a,b) -> a,
                        LinkedHashMap::new
                ));

        System.out.println(ans);

        Map<String, Double> ans2 =  employees.stream()
                .collect(Collectors.groupingBy(Employee::dept, Collectors.summingDouble(Employee::salary)));

        System.out.println(ans2);
    }
}
