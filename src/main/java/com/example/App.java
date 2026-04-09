package com.example;
public class App {
    public int multiply(int a, int b) {
        return a * b;
    }
    public static void main(String[] args) {
        App obj = new App();
        System.out.println("Result = " + obj.multiply(10, 2));
    }
}
