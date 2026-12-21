package com.spsoft;

import java.util.*;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;


public class FunctionalProgramming {

    public record person(String name,String address){};

    @FunctionalInterface
    public interface Greeting {
        public String sayHello(String name);
    }

    private static Greeting greeting = (name) -> "hello" + name;

    ExecutorService executor = Executors.newFixedThreadPool(10);


    public static void main(String[] args) {
        // Define the lists
        List<Integer> list1 = Arrays.asList(1, 2, 3, 4, 5, 6, 7);
        List<Integer> list2 = Arrays.asList(6, 7, 8, 9, 10);

        // Find common values using streams
        List<Integer> commonValues = list1.stream()
                .filter(list2::contains)
                .toList();

        List<Integer> common = new ArrayList<>(list1);
        common.retainAll(list2);

        Set<Integer> set2 = new HashSet<>(list2);
        List<Integer> common1 = list1.stream()
                .filter(set2::contains)
                .toList(); // Requires Java 16+ for toList()

        List<Integer> common2 = list1.stream()
                .filter(e -> list2.stream().anyMatch(e::equals))
                .toList();

        List<Integer> common3 = list1.stream()
                .filter(e -> list2.stream().anyMatch(m -> e.equals(m)))
                .toList();


        list1.stream().filter(e -> list2.stream().anyMatch(e::equals));






        // Print the result
        System.out.println("Common values: " + common2);

        Map<String,Greeting> hm = new HashMap<>();
        hm.computeIfAbsent("greet", g -> greeting);
        System.out.println(hm.get("greet").sayHello("here I am"));
        HashMap<String,Integer> countMap = new HashMap<>();
        countMap.merge("test",1, Integer::sum);
        countMap.merge("test",2, Integer::sum);
        countMap.merge("test",3, Integer::sum);
        countMap.merge("test",-3, Integer::sum);
        System.out.println(countMap);

        List<String> names = Arrays.asList("Alice", "Bob", "Charlie");
        names.stream()
                .filter(name -> name.startsWith("A")).toList();



        FunctionalProgramming fp = new FunctionalProgramming();
        fp.test();

    }

    Runnable r = ()-> { System.out.println("test2"); };
    void test(){
        executor.submit(()->{
           System.out.println("test1");
        });
        executor.submit(r);
    }
}

