package PracticeSet1;

import java.util.Arrays;

public class CopyingElementsofOneArraytoAnother {

    public static void main(String[] args) {

        int[] arr_original={10,20,30,40,50};
        int[] arr_destination=new int[arr_original.length];
        for( int i=0;i<arr_original.length;i++){

                arr_destination[i]=arr_original[i];
            }
        System.out.println("args = " +Arrays.toString(arr_destination));
        }

    }

