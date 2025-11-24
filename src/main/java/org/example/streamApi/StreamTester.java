package org.example.streamApi;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class StreamTester {


    public static void main(String[] args) {
        //Q1 Given a sentence, find the word that has the longest word

        String str = "I am learning streams api in java";
        String ans = Arrays.stream(str.split(" "))
                .max(Comparator.comparing(String::length)).get();
        System.out.println("this is the longest word " + ans);


        //Q2. Remove duplicates from the string and return in the same order
        String str2 = "aaddbbsnsjspppol";
        str2.chars()
                .mapToObj((c) -> (char) c)
                .distinct()
                .forEach(System.out::print);

        //Q3.Find the word that has the second highest length
//        String str3 = "I am learning streams api in java";
//        String s = Arrays.stream(str3.split(" "))
//                .sorted(Comparator.comparing(String::length).reversed())
//                .skip(0)
//                .findFirst().get();

//


        //05 Given a sentence, find the occurrence of each word
        String s4 = "I am lerning java streams api api java";
        Map<String, Long> longMap = Arrays.stream(s4.split(" "))
                .collect(Collectors.groupingBy(x -> x, Collectors.counting()));
        System.out.println(longMap);

        //06 Given a sentence, find the words with a specified number of vowels
        String s6 = "I am lerning java streams api api java";


        //07 Divide he list into

        Map<Boolean, List<Integer>> collect = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9).stream()
                .collect(Collectors.partitioningBy(i -> i % 2 == 0));
        System.out.println(collect);

        //Gicen an word find the occurence of each chracter
        String s8 = "Hello";

        Map<String, Long> collect1 = Arrays.stream(s8.split("")).collect(Collectors.groupingBy(x -> x, Collectors.counting()));
        System.out.println(collect1);

        List<Integer> collect2 = Arrays.asList(1, 2, 3, 5, 5, 8, 9, 0)
                .stream()
                .sorted(Collections.reverseOrder())
                .collect(Collectors.toList());

        System.out.println(collect2);


        List<Integer> collect3 = Arrays.asList(1, 2, 3, 5, 5, 8, 9, 0);
        int[] arr3 = {1,2,4,5,6,7,8};


        int sum = Arrays.stream(arr3)
                .distinct()
                .sum();
        System.out.println(sum);

        //Given a string, find the first non-repeated character
        String s9 = "hello world";
        Character c1 = s9.chars()
                .mapToObj(c -> (char) c)
                .collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new, Collectors.counting()))
                .entrySet()
                .stream()
                .filter(x -> x.getValue() == 1)
                .map(x -> x.getKey())
                .findFirst()
                .get();

        System.out.println("This is the c1 ans " +c1);


        Character c2 = s9.chars()
                .mapToObj(c -> (char) c)
                .collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new, Collectors.counting()))
                .entrySet()
                .stream()
                .filter(x -> x.getValue() > 1)
                .map(x -> x.getKey())
                .findFirst()
                .get();

        System.out.println(c2);


        String[] s10 = {"abc", "123", "456", "xyz"};
        Arrays.stream(s10)
                .filter(x->x.matches("[0-9]+"))
                .map(Integer::valueOf)
                .collect(Collectors.toList());

        List<Integer> nums = Arrays.asList(2, 3, 4, 5, 6, 7);
// Output: 2 * 4 * 6 = 48 ✅

        int product = IntStream.range(0, nums.size())
                .filter(i -> i % 2 == 0)       // even indices
                .map(i -> nums.get(i))         // get value at index
                .reduce(1, (a, b) -> a * b);



    }
}
