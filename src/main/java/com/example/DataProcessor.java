package com.example;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class DataProcessor {

    private final Random random = new Random();

    public void run() {
        List<String> records = generateRecords(1000);
        System.out.println("Processed " + records.size() + " records.");
    }

    public List<String> generateRecords(int count) {
        List<String> records = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            records.add("record-" + i + "-" + random.nextInt(100000));
        }
        return records;
    }

    public int add(int a, int b) {
        return a + b;
    }

    public double average(List<Integer> numbers) {
        if (numbers == null || numbers.isEmpty()) return 0.0;
        return numbers.stream().mapToInt(Integer::intValue).average().orElse(0.0);
    }
}
