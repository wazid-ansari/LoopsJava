package com.wazid.loops;

public class continueStatement
{
    public static void main(String[] args) {

        // 2 3 4 6 8 9
        for(int i = 1; i<=100; i++)
        {
            if(i==14 || i==21)
            {
                continue;     // skip 14 and 21 numbers
            }
            if(i%2==0 || i%3==0)
            {
                System.out.println(i);
            }
        }
    }
}

