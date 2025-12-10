import java.util.Arrays;

public class InsertionSort {
    public static void main(String[] args) {
        

        int[] arr = SelectionSort.generateArray(40);

        // for(int index = 0; index<arr.length; index++){
        //     int b=0;
        //     int store = arr[index];
        //     for(int i = index-1; !(arr[i]<store|| i==-1); i--){

        //         arr[i+1] = arr[i];
        //         b=i-1;
        //     }

        //     arr[b+1] = store;


        // }

        System.out.println(Arrays.toString(arr));

        for(int i =1; i<arr.length; i++){
            int store = arr[i];

            for(int j = i; j>-1; j--){

                if(arr[j]>store){
                    arr[j+1] = arr[j];
                }
                if(arr[j]<store){
                   arr[j+1] = store;
                   break;
                }
                if(j==0){
                    arr[j] = store;
                }

            }

        }
         System.out.println(Arrays.toString(arr));

    }
}
