import java.util.Arrays;

public class MergeSort {
    
    public static int[] mergeSort(int[] arr){
        if(arr.length < 2){
            return arr;
        }
        else{
            int c = arr.length/2;
            
            return conquer(mergeSort(Arrays.copyOf(arr, c)),mergeSort(Arrays.copyOfRange(arr,c, arr.length)));
        }
    }

    public static int[] conquer(int[] a, int[]b){


        int[] sorted = new int[a.length+b.length];
        int positionA = 0;
        int positionB = 0;
        for(int i = 0; i<sorted.length; i++){
            int elementA;
            int elementB;
            if(positionA == a.length){
                elementA = Integer.MAX_VALUE;
            }
            else{
                elementA = a[positionA];
            }

            if(positionB == b.length){
                elementB= Integer.MAX_VALUE;
            }
            else{
                elementB = b[positionB];
            }

            if(elementA > elementB){
                sorted[i] = elementB;
                positionB++;
            }
            else{
                sorted[i] = elementA;
                positionA++;
            
            }



        }

        return sorted;

    }
    public static void main(String[] args) {
        int arr[] = {6,64,1,5,9,3,1,5,6,9};
        System.out.println(Arrays.toString(mergeSort(arr)));
       
    }


}
