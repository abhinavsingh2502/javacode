package com.example;

import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class DataProcessorTest {

    private final DataProcessor processor = new DataProcessor();

    @Test
    void testAdd() {
        assertEquals(5, processor.add(2, 3));
    }

    @Test
    void testGenerateRecords() {
        List<String> records = processor.generateRecords(50);
        assertEquals(50, records.size());
    }

    @Test
    void testAverage() {
        assertEquals(2.0, processor.average(List.of(1, 2, 3)));
    }

    @Test
    void testAverageEmpty() {
        assertEquals(0.0, processor.average(List.of()));
    }
}
