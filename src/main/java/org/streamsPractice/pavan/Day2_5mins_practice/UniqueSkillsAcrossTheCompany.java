package org.streamsPractice.pavan.Day2_5mins_practice;

import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class UniqueSkillsAcrossTheCompany {

    static void main() {

        List<List<Integer>> sample = List.of(List.of(1,2,3),List.of(4,5,6),List.of(7,8,9));

        List<Employee> employees = List.of(
                new Employee("Asha",   "IT",      List.of("Java", "Spring", "SQL")),
                new Employee("Meena",  "IT",      List.of("Java", "Kafka", "Docker")),
                new Employee("Ravi",   "HR",      List.of("Excel", "SQL")),
                new Employee("Kiran",  "Finance", List.of("Excel", "Python")),
                new Employee("Arjun",  "IT",      List.of("Docker", "Kubernetes", "Java"))
        );

        List<Integer> ans = sample.stream()
                .flatMap(sm -> sm.stream())
                .collect(Collectors.toList());

        List<String> ans2 =  employees.stream()
                        .flatMap(emp -> emp.skills().stream())
                        .distinct()
                        .sorted()
                        .collect(Collectors.toList());


        Map<String, Long> countHowManyEmployeesHaveEachSkill = employees.stream()
                .flatMap(emp -> emp.skills().stream())
                        .collect(Collectors.groupingBy(str -> str, Collectors.counting()));

        Map<String,Long> answer = employees.stream()
                .flatMap(emp -> emp.skills().stream())
                .collect(Collectors.groupingBy(str -> str, Collectors.counting()))
                        .entrySet()
                                .stream()
                                        .sorted(Map.Entry.<String, Long>comparingByValue(Comparator.reverseOrder()).thenComparing(Map.Entry.comparingByKey()))
                                                .collect(Collectors.toMap(
                                                        Map.Entry::getKey,
                                                        Map.Entry::getValue,
                                                        (a,b) -> a,
                                                        LinkedHashMap::new
                                                ));

        System.out.println(answer);
    }
}
