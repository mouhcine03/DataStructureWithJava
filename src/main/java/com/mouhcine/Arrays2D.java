package com.mouhcine;

import java.util.Arrays;

public class Arrays2D {
    public static void main(String[] args) {
         /*
    2D Arrays are basically arrays of arrays like a matrix or a grid
    They have almost the same properties of simple arrays but more complicated
     */

        //Declare and fill a 2d array
        char [][] grid=new char[][]{
                new char[]{'-','-','-'},
                new char[]{'-','-','-'},
                new char[]{'-','-','-'}
        };

        //Access a 2d array element
        grid[0][2]='o';

        // printing a 2d array using deepToString
        System.out.printf(Arrays.deepToString(grid));
        System.out.println("\n");

        //nested for loop

        for(int row=0;row<grid.length;row++)
            for (int col=0;col<grid[row].length;col++){
                System.out.print(grid[row][col]);

            }

        //enhanced for loop

        for(char[] row : grid){
            Arrays.fill(row,'0');
        }
        System.out.println("\n");
        System.out.println(Arrays.deepToString(grid));

    }




}
