package com.signal;

import com.signal.core.ConectorBucket;
import com.signal.core.InteratorMenu;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("Running...");

        Scanner scanner = new Scanner(System.in);
        ConectorBucket conectorBucket = new ConectorBucket();

        InteratorMenu menu = new InteratorMenu(scanner, conectorBucket);
        menu.iniciar();

        scanner.close();
    }
}
