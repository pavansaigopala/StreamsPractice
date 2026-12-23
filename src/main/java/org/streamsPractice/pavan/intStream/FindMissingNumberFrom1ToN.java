package org.streamsPractice.pavan.intStream;

import java.util.Arrays;
import java.util.stream.IntStream;

public class FindMissingNumberFrom1ToN {
    static void main() {
        int[] arr = {1, 2, 4, 6, 3, 7, 8};
        int n = 8;

        int totalSum = IntStream
                .rangeClosed(1,n)
                .sum();

        int totalSumUsingFormula = (n * (n+1))/2;


        System.out.println(totalSumUsingFormula);


        int actualSum = Arrays.stream(arr)
                .sum();

        System.out.println(totalSum-actualSum);
    }
}
