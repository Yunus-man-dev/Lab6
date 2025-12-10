import java.util.ArrayList;
import java.util.Arrays;
import java.util.Random;

public class Calculator {
    


    ArrayList<BigInteger> bigIntegers;

    //generating bigIntegers
    //Storing bigIntegers
    //Sorting bigIntegers
    //adding bigIntegers
    //substract bigIntegers
    //multiply bigIntegers
    
    public Calculator( ArrayList<BigInteger> bigIntegers){
       this.bigIntegers = new ArrayList<>(bigIntegers);
    }









    // public void generateBigInteger(BigInteger seed, int number){

    //     for(int i = 0; i<number; i++){

    //         seed = create(seed);
    //         bigIntegers.add(seed);

    //     }
       


    // }
    // //recursive Neuman's Middle algortihm
    // private BigInteger create(BigInteger seed){

    //     // olusani stringe cevirmemiz laizm
    //     // Middle methodu ortadaki n adet digiti almali.



    //     //return BigInteger = Middle(multipication and sum);
    //     // Middle should return a new biginterger at length n , which takes from another bigInteger


    //     return  seed;
    //     // BigInteger a = new BigInteger();
    //     // int newSeed = (int) Math.pow(seed,2)+seed;




    // }

   
     //sum
    public BigInteger addBigInteger(BigInteger a, BigInteger b){

        //eger ayni sayida digitleri varsa
        if(a.compareTo(b) == 0){
            boolean addOne = false;
            String newBig = "";
            for(int i = 0; i<a.findLength(); i++){

                int sum = a.numbers[i] + b.numbers[i];

                if(addOne){
                    sum++;
                    addOne = false;
                }

                if(sum > 9){
                    addOne = true;
                    sum = sum%10;
                }
                newBig += sum;


            }
            //adding one more digit if last element's sum is bigger than 9
            if(addOne)
            newBig += 1;
            newBig = reverse(newBig);
            return new BigInteger(newBig);

        }


        else{
            String newBie;
            if(a.compareTo(b) == 1){

               newBie = addNonEvenNumbers(a, b);
                newBie = reverse(newBie);
            }
            else{
                newBie = addNonEvenNumbers(b, a);
                newBie = reverse(newBie);

            }
                
            return new BigInteger(newBie);

        }

        
    }

    private String addNonEvenNumbers(BigInteger big, BigInteger small){



        boolean addOne = false;
        String newBig = "";
        for(int i = 0; i<small.findLength(); i++){

            int sum = small.numbers[i] + big.numbers[i];

            if(addOne){
                sum++;
                addOne = false;
            }

            if(sum > 9){
                addOne = true;
                sum = sum%10;
            }
            newBig += sum;
           

        }   
        // smalla kadar olan kismi hesapladi
        for(int i = small.findLength();  i<big.findLength(); i++){
            int sum = big.numbers[i];
            if(addOne){
                sum++;
                addOne = false;
            }
            if(sum > 9){
                addOne = true;
                sum = sum%10;
            }
            newBig += sum;



        }
        if(addOne)
        newBig += 1;
    
        return newBig;

    }



    private String reverse(String str){
        String[] arr = str.split("");
        for(int i =0; i<str.length()/2; i++){

            String hold = arr[i];
            arr[i] = arr[arr.length-1-i];
            arr[arr.length-1-i] = hold;

        }
        String reverse ="";
        for(int i = 0; i<arr.length; i++){
            reverse += arr[i];
        }
        return reverse;

    }


    //multipication
    public BigInteger multiple(BigInteger a , BigInteger b){

        if(a.findLength() >= 20 || b.findLength() >= 20){
            //Karabutsa algorithm


            return a;
        }
        else{


            ArrayList<BigInteger> list = new ArrayList<>();
            
            for(int i = 0; i<a.findLength(); i++){

                String newBie = "";
                int elde = 0;
                for(int j = 0; j<b.findLength(); j++){

                   int mult =  a.numbers[i] * b.numbers[j];
                   mult += elde;

                   elde = mult/10;

                   mult %= 10;

                    newBie += mult;

                    

                }
                if(elde != 0){
                    newBie += elde;
                }

                String hold = Math.pow(10,i)+"";
               newBie =  hold.substring(1,hold.length()-2) + newBie;

               newBie = reverse(newBie);
               BigInteger big = new BigInteger(newBie);
                list.add(big);

            }
            BigInteger holder = list.get(0);
            list.remove(0);
            int length = list.size();
            for(int i = 0; i<length; i++){

                holder = addBigInteger(holder, list.get(0));
                list.remove(0);

            }
            return holder;

        }



    }
    private BigInteger karabutsa(BigInteger x, BigInteger y){

        int nX = x.findLength();
        int nY = y.findLength();
        
        int x2 = nX/2;
        int y2 = nY/2;

        BigInteger a = new BigInteger(collision(x2, nX, x.numbers));
        BigInteger b = new BigInteger(collision(x2, nX, x.numbers));
        BigInteger c = new BigInteger(collision(x2, nX, x.numbers));
        BigInteger d = new BigInteger(collision(x2, nX, x.numbers));

        BigInteger alpha = karabutsa(a, c);
        String alp = reverse(alpha.toString());
        String hold = Math.pow(10,nX/2+nY/2)+"";
        alp = hold.substring(1,hold.length()-2) + alp;

        BigInteger a_l = new BigInteger(reverse(alp));

        BigInteger beta = karabutsa(b, c);

        String bet = reverse(alpha.toString());
        String hold2 = Math.pow(10,nX/2+nY/2)+"";
        alp = hold2.substring(1,hold2.length()-2) + bet;

        BigInteger b_t = new BigInteger(reverse(bet));

        BigInteger gama = karabutsa(a, d);

        // BigInteger b_g = addBigInteger(gama, beta);

        BigInteger delta = karabutsa(b, d);


        return delta;



    }


    private String collision(int start, int finish, int[] arr){
        //returns the reverse string starting at start and finishes one before fnish

        String hold = "";

        for(int i = finish -1; i>= start; i--){

            hold += arr[i]+"";

        }

        return hold;

    }



    public void generateBigIntegers(int number, BigInteger in){

        int n = in.findLength() ;
        for(int i = 0; i<number; i++){
            in = generate(in,n);
            bigIntegers.add(in);
            
        }

    }

    public BigInteger generate(BigInteger in,int n){

        BigInteger total = addBigInteger(multiple(in, in),in);
      

        int length = total.findLength();
        while(length < 2*n){
            total.numbers[length] = 0;
            length++;
        }
        String holder = "";
        int c = 0;
        for(int i = length/2 ; i > length/2 -n+c ; i--){

            if(holder.length() == 0 && total.numbers[i] == 0){
                i += 2;
                c++;
            }
            else{
                holder += total.numbers[i];
            }

        }
        return new BigInteger(holder);


    }

    public BigInteger[] showMergedSort(){
        BigInteger[] arr = new BigInteger[bigIntegers.size()];
        for(int i = 0; i<arr.length; i++){
            arr[i] = bigIntegers.get(i);
        }
       return  mergeSort(arr);
    }

     public  BigInteger[] mergeSort(BigInteger[] arr){
        if(arr.length < 2){
            return arr;
        }
        else{
            int c = arr.length/2;
            
            return conquer(mergeSort(Arrays.copyOf(arr, c)),mergeSort(Arrays.copyOfRange(arr,c, arr.length)));
        }
    }

    public  BigInteger[] conquer(BigInteger[] a, BigInteger[]b){


        BigInteger[] sorted = new BigInteger[a.length+b.length];
        int positionA = 0;
        int positionB = 0;
        for(int i = 0; i<sorted.length; i++){
            BigInteger elementA = new BigInteger("1");
            BigInteger elementB = new BigInteger("1");
            if(positionA == a.length){
                elementA.maximze();
            }
            else{
                elementA = a[positionA];
            }

            if(positionB == b.length){
                elementB.maximze();
            }
            else{
                elementB = b[positionB];
            }

            if(elementA.compareTo(elementB) == 1){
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





/////////////////////////

private void swap(int i, int j) {
        BigInteger temp = bigIntegers.get(i);
        bigIntegers.set(i, bigIntegers.get(j));
        bigIntegers.set(j, temp);
    }

   
    // 1. BUBBLE SORT
  
    public void bubbleSort() {
        int n = bigIntegers.size();
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                // compareTo returns 1 if left is greater than right
                if (bigIntegers.get(j).compareTo(bigIntegers.get(j + 1)) > 0) {
                    swap(j, j + 1);
                }
            }
        }
    }


    // 2. STANDARD QUICKSORT (Last element as pivot)
  
    public void quickSort() {
        if (bigIntegers.size() > 0) {
            quickSortRecursion(0, bigIntegers.size() - 1);
        }
    }

    private void quickSortRecursion(int low, int high) {
        if (low < high) {
            int pi = partition(low, high);
            quickSortRecursion(low, pi - 1);
            quickSortRecursion(pi + 1, high);
        }
    }

    // Standard partition using the last element as pivot
    private int partition(int low, int high) {
        BigInteger pivot = bigIntegers.get(high);
        int i = (low - 1); // index of smaller element

        for (int j = low; j < high; j++) {
            // If current element is smaller than or equal to pivot
            if (bigIntegers.get(j).compareTo(pivot) <= 0) {
                i++;
                swap(i, j);
            }
        }
        // Place pivot in the correct position
        swap(i + 1, high);
        return i + 1;
    }

    // ---------------------------------------------------------
    // 3. QUICKSORT WITH RANDOM PIVOT
    // ---------------------------------------------------------
    public void quickSortRandom() {
        if (bigIntegers.size() > 0) {
            quickSortRandomRecursion(0, bigIntegers.size() - 1);
        }
    }

    private void quickSortRandomRecursion(int low, int high) {
        if (low < high) {
            int pi = partitionRandom(low, high);
            quickSortRandomRecursion(low, pi - 1);
            quickSortRandomRecursion(pi + 1, high);
        }
    }

    private int partitionRandom(int low, int high) {
        // Generate random index between low and high
        Random rand = new Random();
        int randomPivotIndex = rand.nextInt(high - low + 1) + low;

        // Swap the random pivot with the last element
        swap(randomPivotIndex, high);

        // Call the standard partition
        return partition(low, high);
    }

    // ---------------------------------------------------------
    // 4. QUICKSORT WITH MEDIAN-OF-THREE PIVOT
    // ---------------------------------------------------------
    public void quickSortMedian() {
        if (bigIntegers.size() > 0) {
            quickSortMedianRecursion(0, bigIntegers.size() - 1);
        }
    }

    private void quickSortMedianRecursion(int low, int high) {
        if (low < high) {
            int pi = partitionMedian(low, high);
            quickSortMedianRecursion(low, pi - 1);
            quickSortMedianRecursion(pi + 1, high);
        }
    }

    private int partitionMedian(int low, int high) {
        int mid = low + (high - low) / 2;
        
        // Find the index of the median value among low, mid, and high
        int pivotIndex = getMedianIndex(low, mid, high);

        // Swap median pivot to the end (high) so we can use standard partition logic
        swap(pivotIndex, high);

        return partition(low, high);
    }

    // Helper to find the index of the median value among three indices
    private int getMedianIndex(int a, int b, int c) {
        BigInteger valA = bigIntegers.get(a);
        BigInteger valB = bigIntegers.get(b);
        BigInteger valC = bigIntegers.get(c);

        // Check if A is the median
        if ((valA.compareTo(valB) > 0) != (valA.compareTo(valC) > 0)) {
            return a;
        }
        // Check if B is the median
        else if ((valB.compareTo(valA) > 0) != (valB.compareTo(valC) > 0)) {
            return b;
        }
        // Otherwise C is the median
        else {
            return c;
        }
    }






}
