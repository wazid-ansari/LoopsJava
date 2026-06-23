package com.wazid.loops;

import java.util.Scanner;

public class Prime
{
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println(" enter number");
        int n = sc.nextInt();
        boolean flag = false;    // false means prime
        for(int i = 2; i<n; i++)
        {
            if(n%i == 0)      // i is the factor of n
            {
               flag = true;   // true means composite number
                break;
            }
        }
        if(n == 1)
        {
            System.out.println(" neither prime nor composite...");
        }
        else if (flag==false)
        {
            System.out.println(" prime number");
        }
        else {
            System.out.println(" composite number...");
        }
    }
}
