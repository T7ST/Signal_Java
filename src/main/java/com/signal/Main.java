package com.signal;

import com.signal.core.ConectorBucket;
import com.signal.core.ConsoleMenu;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("Running...");

        Scanner scanner = new Scanner(System.in);
        ConectorBucket conectorBucket = new ConectorBucket();

        ConsoleMenu menu = new ConsoleMenu(scanner, conectorBucket);
        menu.iniciar();

        scanner.close();
    }
}
