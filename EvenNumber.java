package com.wazid.loops;

public class EvenNumber
{
    public static void main(String[] args) {
        // print the all even number 1 - 100

        for(int i = 1; i<=100; i++)
        {
            if(i%2==0)
            {
                System.out.println(i);
            }
        }
    }
}
