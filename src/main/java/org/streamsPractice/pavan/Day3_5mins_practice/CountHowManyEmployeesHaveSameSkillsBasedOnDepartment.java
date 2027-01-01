package org.streamsPractice.pavan.Day3_5mins_practice;

import com.sun.source.tree.Tree;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class CountHowManyEmployeesHaveSameSkillsBasedOnDepartment {

    static void main() {
        List<Employee> employees = List.of(
                new Employee("Asha",   "IT",      List.of("Java", "Spring", "SQL")),
                new Employee("Meena",  "IT",      List.of("Java", "Kafka", "Docker")),
                new Employee("Ravi",   "HR",      List.of("Excel", "SQL")),
                new Employee("Kiran",  "Finance", List.of("Excel", "Python")),
                new Employee("Arjun",  "IT",      List.of("Docker", "Kubernetes", "Java"))
        );

        Map<String, Map<String, Long>> ans =  employees.stream()
                .flatMap(emp -> emp.skills().stream().map(skill -> Map.entry(emp.dept(), skill)))
                .collect(Collectors.groupingBy(
                        Map.Entry::getKey,
                        TreeMap::new,
                        Collectors.groupingBy(Map.Entry::getValue,TreeMap::new, Collectors.counting())));


        System.out.println(ans);
  /*
        employees.stream()
                .collect(Collectors.groupingBy(emp -> emp.dept(), TreeMap::new,
                        Collectors.groupingBy(ent -> ent.skills().stream().flatMap(str -> str),TreeMap::new,Collectors.counting())))



                .entrySet()
                .stream()
                .collect(Collectors.mapping(
                        Map.Entry::getKey,
                        Map.Entry::getValue,
                        LinkedHashMap::new,

                ));

                */


    }
}
