package org.example;

import javax.swing.plaf.basic.BasicInternalFrameTitlePane;
import java.lang.reflect.Array;
import java.util.Arrays;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        int[][] arr = {
                {70,61,72,83,38},
                {7,2,76,4,99},
                {28,9,13,78,19},
                {68,84,41,62,18},
                {37,57,40,13,50}
        };

        BubbleSort bubbleSort = new BubbleSort();

        System.out.println("Before Sorting: ");
        System.out.println(Arrays.deepToString(arr));

        System.out.println("After Sorting: ");
        for (int i = 0; i < arr.length; i++) {
            System.out.println(Arrays.toString(bubbleSort.bubbleSort(arr[i])));
        }
    }
}
