package org.example;

import org.example.services.OrderService;

public class Main {
    public static void main(String[] args) {
        String inputFilePath = args.length > 0 ? args[0] : "src/main/resources/input.txt";

        OrderService.run(inputFilePath);
    }
}
