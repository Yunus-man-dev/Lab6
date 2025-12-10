public class BigInteger implements Comparable<BigInteger> {
    
   
    int[] numbers = new int[200];

    //constructor
    public BigInteger(String str) throws NumberFormatException{

        int number = 0;
        initialize();

        if(str.length() < 200)
            number = str.length();
        
        else
            number = 200;


        for(int i = 0; i<number; i++){


            numbers[i] = Integer.parseInt(str.charAt(str.length()-i-1)+"");

        }

    }

    private void initialize(){

        for(int i =0; i<200; i++){
            numbers[i] = -1;
        }

    }


    public int compareTo(BigInteger b){

        int thisLength = this.findLength();
        //first compare the number of digits

        if(thisLength > b.findLength()){
            return 1;
        }
        else if(thisLength < b.findLength()){
            return -1;
        }
        else{

            //same amount of numbers, so take the biggest one, compare it. If they are equal,go to
            // other digit.
            //if one of them is biggr than other, return accordingly

            for(int i = 0; i<thisLength; i++){

                int holderA = this.numbers[thisLength-1-i];
                int holderB = b.numbers[thisLength-1-i];

                if(holderA > holderB)
                    return 1;
                if(holderA < holderB)
                    return -1;

            }

            return 0;



        }


      




    }

    public int findLength(){
        int i = 0;

        while(i != 200 && numbers[i] != -1){
            i++;
        }
        return i;


    }

    public String toString(){
        String s = "";
        for(int i = findLength()-1; i>=0; i--){
            s += numbers[i];
        }
        // for(int i = 0; i<this.findLength(); i++){
        //     s += numbers[i];
        // }
        return s;

    }
     //sum
    
    public  void maximze(){
        for(int i =0; i<numbers.length; i++){
            numbers[i] = 9;
        }
    }



}
