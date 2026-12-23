package org.streamsPractice.pavan.intStream;

import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class IntStreamPracticeQuestions {

    public static void main(String[] args) {
        String s = "interview";

        char[] arr = s.toCharArray();

        // reverse string

        IntStream.range(0, (s.length() / 2)).forEach(i -> {
            char tempChar = arr[i];
            arr[i] = arr[s.length() - i - 1];
            arr[s.length() - i - 1] = tempChar;
        });

        String newString = String.valueOf(arr);
       // System.out.println(newString);

        // other way
        reverseStringUsingIntStreamJoining(s);
    }


    public static void reverseStringUsingIntStreamJoining(String s) {

        String ans =
                IntStream
                        .range(0, s.length())
                        .mapToObj(num -> String.valueOf(s.charAt(s.length()-num-1)))
                        .collect(Collectors.joining());

        System.out.println(ans);
    }

}