package org.streamsPractice.pavan.intStream;

import java.util.stream.IntStream;

public class FindAllTheIndexesWhereAGivenCharacterAppearsInAString {

    public static void main(String[] args){
        String s = "programming";
        char ch = 'm';

        int[]  ans = IntStream
                .range(0, s.length())
                .filter(index -> s.charAt(index) == ch)
                .toArray();

         String sAns = IntStream
                .range(0, s.length())
                .filter(index -> s.charAt(index) == ch)
                    .toString();

         System.out.println(sAns);

        for(int i: ans){
            System.out.println(i);
        }
    }
}
