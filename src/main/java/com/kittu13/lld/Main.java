package com.kittu13.lld;

import com.kittu13.lld.chainOfRes.DebugLogProcessor;
import com.kittu13.lld.chainOfRes.ErrorLogProcessor;
import com.kittu13.lld.chainOfRes.InfoLogProcessor;
import com.kittu13.lld.chainOfRes.LoggProcessor;
import com.kittu13.lld.state.Coin;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import static java.util.stream.Collectors.*;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
//        Stream.of("Apple", "Banana", "Cherry").toList();
//        Stream.of("Apple", "Banana", "Cherry").collect(Collectors.toList());
//        Arrays.asList("Apple", "Banana", "Cherry");
//        List.of("Apple", "Banana", "Cherry");
//        record Product(int price, String name){};
//        Stream<Product> st = Stream.of(new Product(11,"sai"),
//                new Product(21,"krishna"),
//                new Product(31,"dhoni"),
//        new Product(40,"dhoni"));
////        Map<String, Integer> mp =  st.collect(Collectors.groupingBy(Product::name, Collectors.summingInt(Product::price)));
////         System.out.println(mp);
//        var partition = st.collect(Collectors.partitioningBy(p -> p.price > 20));
//        //        LoggProcessor logger = new ErrorLogProcessor(new DebugLogProcessor(new InfoLogProcessor(null)));
////        logger.log(1, "Hello world");
////        logger.log(2, "its working");
////        logger.log(3, "its not working");
////        List<String> givenList = Arrays.asList("a", "a", "ccc", "dd", "dd");
////        List<Integer> nums = Arrays.asList(1,3,43,21,41,1);
////        nums.stream().sorted().findFirst();
////        List<String> a = givenList.stream().filter(e -> e.length() > 1).collect(toList());
////        List<String> b = givenList.stream().filter(e -> e.length() > 1).collect(Collectors.toCollection(ArrayList::new));
////        givenList.stream().collect(toMap(Function.identity(), e -> e.length()));
////        String s = givenList.stream().collect(Collectors.joining("x"));
////        Double result = givenList.stream()
////                .collect(averagingDouble(String::length));
////        givenList.stream().findFirst().get();
////        givenList.stream().allMatch(i -> i.length() >=1);
////          Map<String, List<String>> studentsBySubject  = givenList.stream().collect(groupingBy(e -> e));
////        int number =11;
////        number |= number >> 2;
////        System.out.println(studentsBySubject);
////        List<String> ss =  studentsBySubject.entrySet().stream().filter(e -> e.getValue() > 1).map(e -> e.getKey()).collect(toList());
//        String inputString = "Java Concept Of The Day";
//        List<Character> ls =  inputString.replace(" ", "").toLowerCase().
//                chars().mapToObj(c -> (char) c).collect(Collectors.groupingBy(
//                Function.identity(), Collectors.counting()
//        )).entrySet().stream().filter(e -> e.getValue() > 1).map(e -> e.getKey()).collect(Collectors.toList());
//        var llist = Arrays.asList("ksdnfs", "sdad");
//        System.out.println(ls);

        String s = "adsadasdas";

        s.chars().mapToObj(e -> (char) e).distinct().collect(Collectors.joining());

    }
}