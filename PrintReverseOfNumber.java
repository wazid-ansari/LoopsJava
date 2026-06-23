package com.wazid.loops;

public class PrintReverseOfNumber
{
    public static void main(String[] args) {
        //int n = 10899;
//        int n = 2345678;
//        while(n > 0)
//        {
//            int lastDigit = n%10;    // 9
//            System.out.print(lastDigit);
//
//            // remove last digit
//            n = n/10;   // n = 10899 -> 1089
//        }
        
        int n = 10899;
        
        int reverse = 0;
        while(n>0)
        {
            int lastDigit = n%10;
            reverse = (reverse*10) + lastDigit;
            n = n/10;   // remove last digit
        }
        System.out.println(reverse);

    }
}
