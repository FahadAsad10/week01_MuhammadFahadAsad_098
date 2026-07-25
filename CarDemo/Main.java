/*
 * Student Name: Muhammad Fahad Asad
 * Seat No: XXX098
 * Course: Object-Oriented Programming
 * Lab: Week 1
 * File: Main.java
 */

public class Main {

    public static void main(String[] args) {

        // Creating two independent Car objects
        Car bmw = new Car();
        Car tesla = new Car();

        // Setting details
        bmw.setDetails("BMW", "Black");
        tesla.setDetails("Tesla", "Red");

        // BMW actions
        bmw.startEngine();
        bmw.drive();
        bmw.moveFast();
        bmw.moveLeft();
        bmw.turboMode();
        bmw.displayState();

        // Tesla actions
        tesla.startEngine();
        tesla.drive();
        tesla.moveSlow();
        tesla.moveRight();
        tesla.displayState();

        // Stop BMW
        bmw.stopEngine();
        bmw.displayState();

        // Tesla should still be independent
        tesla.displayState();
    }
}