package org.example;

import java.util.*;

public class Main {

    private static final int SIZE = 1_000_000;
    private static final int SEARCH_COUNT = 10_000;

    public static void main(String[] args) {

        List<String> arrayList = new ArrayList<>();
        List<String> linkedList = new LinkedList<>();
        Set<String> hashSet = new HashSet<>();
        Set<String> treeSet = new TreeSet<>();

        System.out.println("Generating data...");

        for (int i = 0; i < SIZE; i++) {
            String email = "user" + i + "@gmail.com";

            arrayList.add(email);
            linkedList.add(email);
            hashSet.add(email);
            treeSet.add(email);
        }

        System.out.println("Data generated!");
        System.out.println();

        benchmark("ArrayList", arrayList);
        benchmark("LinkedList", linkedList);
        benchmark("HashSet", hashSet);
        benchmark("TreeSet", treeSet);
    }

    private static void benchmark(String name,
                                  Collection<String> collection) {

        Random random = new Random();

        long start = System.nanoTime();

        for (int i = 0; i < SEARCH_COUNT; i++) {

            String target =
                    "user" + random.nextInt(SIZE) + "@gmail.com";

            collection.contains(target);
        }

        long end = System.nanoTime();

        System.out.printf(
                "%-12s : %.2f ms%n",
                name,
                (end - start) / 1_000_000.0
        );
    }
}