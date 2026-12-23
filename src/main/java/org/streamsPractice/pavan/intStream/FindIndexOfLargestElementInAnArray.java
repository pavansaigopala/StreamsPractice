package org.streamsPractice.pavan.intStream;

import java.util.Comparator;
import java.util.Optional;
import java.util.stream.IntStream;

public class FindIndexOfLargestElementInAnArray {

    static void main() {
        int[] arr = {3, 7, 2, 9, 5};

        Optional<Integer> ans = IntStream.range(0, arr.length)
                .boxed()
                .max( (i,j) -> arr[i]-arr[j]);

        Optional<Integer> ans1 = IntStream.range(0, arr.length)
                .boxed()
                .max( Comparator.comparingInt( i -> arr[i]));

        System.out.println(ans.get());
        System.out.println(ans1.get());

    }
}
