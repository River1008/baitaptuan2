package tuan2lthdt;

import java.util.Scanner;

public class bai3_tinhtongcacsoletu1denn {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhap vao so n: ");
        int n = sc.nextInt();
        int sum = 0;
        int i = 1;
        while (i <= n) {
            if (i % 2 != 0) {
                sum = sum + i;
            }
            i++;
        }
        System.out.println("Tong cac so le tu 1 den " + n + " = " + sum);
    }
}
