package org.example.services;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class OrderService {

    public static void run(String inputFilePath) {
        try (BufferedReader reader = new BufferedReader(new FileReader(inputFilePath))) {

            OrderLineProcessorService processor = new OrderLineProcessorService(new DiscountService());
            String line;

            while ((line = reader.readLine()) != null) {
                System.out.print(processor.process(line));
            }

        } catch (IOException e) {
            System.err.println("Error reading input file: " + e.getMessage());
        } finally {
            System.out.println("\nFinished");
        }
    }
}
