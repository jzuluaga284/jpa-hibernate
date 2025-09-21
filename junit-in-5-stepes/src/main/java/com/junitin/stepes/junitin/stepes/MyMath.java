package com.junitin.stepes.junitin.stepes;

public class MyMath {

    public int calculateSum(int [] numbers){

        int count = 0;

        for(int number: numbers){
            count = count + number;
        }

        return count;

    }
}
