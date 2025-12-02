package com.mouhcine;

import java.util.Arrays;

public class TheArrays {
    public static void main(String[] args) {

/*
        Arrays are :
        -Fixed in size
        -store same data type
        -Fast for data retrievals
        -Compact memory usage if size is known
*/
        //Declare and allocate an array

        String[] animals =new String[3];

        //Assigne values
        animals[0]="Dog";
        animals[1]="Cat";
        animals[2]="Bird";

        //access array elements
        System.out.println(animals[0]);

        //Array length
        System.out.println(animals.length);

        //Looping through an array
        //1. using a simple for loop
        for (int i = 0; i < animals.length; i++) {
            System.out.println(animals[i]);
        }
        //2.using enhanced for loop

        for(String animal : animals) {
            System.out.println(animal);
        }

        //3.using streams
        Arrays.stream(animals).forEach(System.out::println);

        //the Arrays utility class gives many useful pre-defined static methods to work with arrays.

        int [] numbers ={1,8,3,6,5};
        System.out.printf(Arrays.toString(numbers)); //printing the array
        Arrays.sort(numbers);
        System.out.printf(Arrays.toString(numbers)); //sorting the array

        int[] newNumbers=Arrays.copyOf(numbers,10);//copying the first array to the second one
        System.out.println(Arrays.toString(newNumbers));




    }

}
