package tuan2lthdt;

import java.util.Scanner;

public class bai4_tongcacsotu1denndungfor {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhap n: ");
        int n = sc.nextInt();
        int sum = 0;
        for (int i = 1; i <= n; i++) {
            sum = sum + i;
        }
        System.out.println("Tong tu 1 den " + n + " = " + sum);
    }
}

