package com.mouhcine;

import java.util.Stack;

public class TheStacks {
    public static void main(String[] args) {


        /*

        The stack implementation represent a LIFO stack of object
        if we access the stack implementation class we're going to see that: it extends the vector interface with 5 operations : push, pop ,peek ,search,isEmpty...
         */
        //Creating a stack
        Stack<Integer> stack = new Stack<>();
        //Adding elements
        stack.push(1);
        stack.push(2);
        stack.push(3);
        //retrieve the element is top
        System.out.println(stack.peek());

        //size of the stack
        System.out.println(stack.size());
        //pop an elements (The last in the stack)
        System.out.println(stack.pop());
        System.out.println(stack.size());//the size decrees after the pop

        //checking if a stack is empty
        System.out.println(stack.isEmpty());

        //search
        System.out.println(stack.search(2));

    }
}
