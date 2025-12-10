import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Scanner;

public class Deneme {
    public static void main(String[] args) {
        
        //   Scanner in = new Scanner(System.in);
        // System.out.print("Input: ");
        // long a = in.nextLong();

        BigInteger a = new BigInteger("0");
        BigInteger b = new BigInteger("12");
        BigInteger c = new BigInteger("12345");
        BigInteger d = new BigInteger("107");
        ArrayList<BigInteger> arr = new ArrayList<>();
        // arr.add(a);
        // arr.add(b);
        // arr.add(c);
        Calculator calc = new Calculator(arr);
        // System.out.println(a);
        //  System.out.println(b);

        // System.out.println(calc.addBigInteger(a, b));

        // System.out.println(Arrays.toString(c.numbers));
       calc.generateBigIntegers(10,d);
    //     System.out.println(calc.bigIntegers);
        // System.out.println(d);
        // System.out.println(Arrays.toString(calc.showMergedSort()));
        calc.quickSortRandom();
        System.out.println(calc.bigIntegers);

    }
}
