package com.wazid.loops;

import java.util.Scanner;

public class AP
{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println(" Enter number");
        int n = sc.nextInt();

//        for(int i = 1; i<=2*n-1; i+=2)  // a+(n-1)d = 1+(n-1)2  // an = 2n-1
//        {
//
//            System.out.println(i);
//        }
          int a = 4, d = 3;
          for(int i = 1; i<=n; i++)
          {
              System.out.println(a + " ");
              a +=d;
          }
    }
}
