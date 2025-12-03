package com.mouhcine;

import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

public class TheLists {
    public static void main(String[] args) {
        /*
        List is an interface that extend the collection interface :
        -An ordered collection
        -Allow duplicate
        -Not fixed in size like arrays
        -it has multiple different implementation like : ArrayList , Stack , vector ...
         */

        //1-ArraysList

        //Creating an arrayList
        List<String> animals = new ArrayList<>();
        //adding elements
        animals.add("cats");
        animals.add("dogs");
        //checking an element if exists
        System.out.println(animals.contains("cats"));
        System.out.println(animals.contains("birds"));
        //printing
        System.out.println(animals);
        //looping through with enhanced for loop

        for(String animal : animals){
            System.out.println(animal);
        }

        ///looping through with for each
        animals.forEach(System.out::println);

        /*
         There is a bunch of predefined methode that we can use to better manipulate arrayList like : size , is empty , get first ....
         */






    }
}
