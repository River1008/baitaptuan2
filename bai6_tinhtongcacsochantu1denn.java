package tuan2lthdt;

import java.util.Scanner;

public class bai6_tinhtongcacsochantu1denn {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhap vao so n: ");
        int n = sc.nextInt();
        int sum = 0;
        for (int i = 1; i <= n; i++) {
            if (i % 2 == 0) {
                sum = sum + i;
            }
        }
        System.out.println("Tong cac so chan tu 1 den " + n + " = " + sum);
    }
}