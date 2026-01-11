package tuan2lthdt;

import java.util.Scanner;

public class bai2_tongtu1denndungwhile {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhap vao so n: ");
        int n = sc.nextInt();
        int sum = 0;
        int i = 1;
        while (i <= n) {
            sum = sum + i;
            i++;
        }
        System.out.println("Tong tu 1 den " + n + " = " + sum);
    }
}
