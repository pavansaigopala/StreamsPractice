package org.streamsPractice.pavan.Day2_5mins_practice;

import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.stream.Collector;
import java.util.stream.Collectors;

public class ListTheNamesOfTheEmployees {

    static void main() {
        List<Employee> employees = List.of(
                new Employee("Asha",   "IT",      List.of("Java", "Spring", "SQL")),
                new Employee("Meena",  "IT",      List.of("Java", "Kafka", "Docker")),
                new Employee("Ravi",   "HR",      List.of("Excel", "SQL")),
                new Employee("Kiran",  "Finance", List.of("Excel", "Python")),
                new Employee("Arjun",  "IT",      List.of("Docker", "Kubernetes", "Java"))
        );

        Map<String, List<String>> ans = employees.stream()
                .flatMap(emp -> emp.skills().stream().map(
                        skill -> Map.entry(skill, emp.name())
                )).collect(Collectors.groupingBy(ent -> ent.getKey(), TreeMap::new,
                       Collectors.mapping(val -> val.getValue(), Collectors.toList())
                ));

        System.out.println(ans);

    }
}
