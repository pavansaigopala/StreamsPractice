package org.streamsPractice.pavan.intStream;
import java.util.stream.IntStream;

public class ValidateIntegerArrayIsSortedInAscendingOrder {

    static void main() {
        int[] arr = {1, 3, 5, 5, 9};

        boolean ans =
                IntStream
                .range(1,arr.length)
                .allMatch(i -> arr[i]>=arr[i-1]);

        System.out.println(ans);
    }
}
