package org.streamsPractice.pavan.Day3_5mins_practice;

import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.stream.Collectors;

public class ListNamesOfEmployeesWhoKnowJava {
    static void main() {

        List<Employee> employees = List.of(
                new Employee("Asha",   "IT",      List.of("Java", "Spring", "SQL")),
                new Employee("Meena",  "IT",      List.of("Java", "Kafka", "Docker")),
                new Employee("Ravi",   "HR",      List.of("Excel", "SQL")),
                new Employee("Kiran",  "Finance", List.of("Excel", "Python")),
                new Employee("Arjun",  "IT",      List.of("Docker", "Kubernetes", "Java"))
        );


        Map<String, List<String>> ans =  employees.stream()
                .collect(Collectors.groupingBy(Employee::dept, TreeMap::new,
                        Collectors.filtering(str -> str.skills().contains("Java"), Collectors.mapping(
                                employee -> employee.name(),
                                Collectors.toList()
                        ))));

        System.out.println(ans);
    }
}
