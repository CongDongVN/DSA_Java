package com.example.utils;
import java.util.*;
public class Main {
    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
        System.out.print("Nhập số tiền: ");
        double p = sc.nextDouble();
        System.out.print("Nhập số thời gian: ");
        int t = sc.nextInt();
        System.out.print("Nhập lãi suất: ");
        float r = sc.nextFloat();
        double I = (p * t * r) / 100;
        System.out.println("Lãi xuất cơ bản là: " + I);
        System.out.flush(); // Ensure output is displayed
        sc.close();
    }
}
