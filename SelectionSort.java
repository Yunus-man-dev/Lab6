import java.util.Arrays;
import java.util.Random;

import javax.swing.plaf.synth.SynthSplitPaneUI;

public class SelectionSort {
    
    // find the smallest element
    //swap it by the element at the end of the unsorted tail.
    // unsorted tail.

    // int location = 0;
    int[] arr;
    public SelectionSort(int[]arr){

        this.arr = arr;

    }
    public void selectionSort(){
        int b = Integer.MIN_VALUE;
        for (int i = 0; i<arr.length; i++){

            int location = findSmallestElement(b, arr);
            //swap the location of smallest and the i'th one
            int holder = arr[i];
            arr[i] = arr[location];
            arr[location] = holder;
            
            b =arr[i];
        }

    }


    // returns the location of smallest element that is bigger than a 
    private int findSmallestElement(int a, int[]arr){
        int smallest = Integer.MAX_VALUE;

        for(int i =0; i<arr.length; i++){

            if(arr[i] >= a && smallest <= arr[i]){
                return i;
            }

        }
        return 0;


    }


    public static int[] generateArray(int size){
        int[]arr = new int[size];
        Random rand = new Random();
        for(int i = 0; i<arr.length; i++){
            arr[i] = rand.nextInt(0,100);
        }
        return arr;
    }

    public static void main(String[] args) {
        int[]arr = new int[100000];
        // SelectionSort sel = new SelectionSort(arr);
        // sel.selectionSort();
        // System.out.println(Arrays.toString(arr));
        Random rand = new Random();
        for(int i = 0; i<arr.length; i++){
            arr[i] = rand.nextInt(0,10000);
        }

        System.out.println(Arrays.toString(arr));
       long startTime = System.currentTimeMillis();
        for(int index = 0; index<arr.length; index++){

            int smallest = arr[index];
            int location = index;

            for(int i = index; i< arr.length; i++){

                if(arr[i] < smallest){
                    smallest = arr[i];
                    location = i;
                }
            }

            //swap elements
            int holder = arr[index];
            arr[index] = arr[location];
            arr[location] = holder;



        }

        long endTime = System.currentTimeMillis();

    System.out.println(Arrays.toString(arr));
    System.out.println(endTime-startTime);
        



    }



}
