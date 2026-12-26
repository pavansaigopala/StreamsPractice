package org.streamsPractice.pavan.Day1_5mins_practice;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.OptionalDouble;
import java.util.function.Function;
import java.util.stream.Collectors;

public class SplitEmployeesWhoAvgIsMoreThanCompanyAverageSalary {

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

        OptionalDouble ans = employees.stream()
                        .mapToDouble(emp -> emp.salary())
                                .average();

        System.out.println(ans);



        Map<Boolean, List<String>> map = employees.stream()
                .collect(Collectors.partitioningBy(emp -> emp.salary() > ans.getAsDouble(),
                        Collectors.mapping(emp -> emp.name(), Collectors.toList())));

        System.out.println(map);
    }
}
