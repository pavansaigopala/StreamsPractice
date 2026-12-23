package org.streamsPractice.pavan.arrayInput;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Day1 {

    public static void main(String[] args){

        int[] arr = {4, 2, 2, 8, 4, 4, 9, 2, 7, 4};
        List<Integer> finalList = new ArrayList<>();
        Map<Integer, Long> freqsorterMap = Arrays.stream(arr)
                .boxed()
                .collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new ,Collectors.counting()));

        freqsorterMap.forEach((k,v) -> {
            for(int i=0; i<v; i++){
                finalList.add(k);
            }
        });

        System.out.println(finalList);
    }
}
