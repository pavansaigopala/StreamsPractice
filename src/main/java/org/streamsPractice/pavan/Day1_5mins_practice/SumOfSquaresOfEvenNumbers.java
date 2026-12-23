package org.streamsPractice.pavan.Day1_5mins_practice;

import java.util.List;

public class SumOfSquaresOfEvenNumbers {

    static void main() {
        List<Integer> nums = List.of(3, 8, 5, 12, 7, 6);

        // sum of squares of even numbers

        // find all even numbers
        // perform squares of numbers
        // sum

        int sumOfSquaresOfEvenNumbers = nums.stream()
                .filter(num -> (num%2==0))
                .mapToInt(num -> (num * num))
                .sum();


        System.out.println(sumOfSquaresOfEvenNumbers);
    }
}
