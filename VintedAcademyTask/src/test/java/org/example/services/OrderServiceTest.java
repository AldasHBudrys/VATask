package org.example.services;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.*;

import static org.junit.jupiter.api.Assertions.assertTrue;

class OrderServiceTest {

    private final ByteArrayOutputStream outContent = new ByteArrayOutputStream();
    private final PrintStream originalOut = System.out;

    @BeforeEach
    void redirectOutput() {
        System.setOut(new PrintStream(outContent));
    }

    @Test
    void processesFileCorrectly() throws IOException {
        File tempFile = File.createTempFile("orders", ".txt");
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(tempFile))) {
            writer.write("2025-12-01 S LP\n");  // valid order
            writer.write("2025-12-01 L LP\n");  // valid order
            writer.write("invalid-line\n");     // invalid order
        }

        OrderService.run(tempFile.getAbsolutePath());

        String output = outContent.toString();

        assertTrue(output.contains("2025-12-01 S LP"), "Output should include first valid order");
        assertTrue(output.contains("2025-12-01 L LP"), "Output should include second valid order");
        assertTrue(output.contains("invalid-line Ignored"), "Invalid line should be marked Ignored");
    }
}
