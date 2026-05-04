package Cap_do_2;

import java.util.Scanner;

public class Bai_tap_1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhập thu nhập: ");
        double income = sc.nextDouble();

        System.out.println("Thuế: " + calculateTax(income));
    }

    public static double calculateTax(double income) {
        if (income <= 5) return income * 0.05;
        else if (income <= 10) return income * 0.1;
        else if (income <= 18) return income * 0.15;
        else if (income <= 32) return income * 0.2;
        else if (income <= 52) return income * 0.25;
        else if (income <= 80) return income * 0.3;
        else return income * 0.35;
    }
}