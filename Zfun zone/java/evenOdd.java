import java.math.BigInteger;
import java.util.ArrayList;
import java.util.stream.IntStream;

public class evenOdd {
    public static void main(String[] args) 
        File file = new File( completePath("EXAMPLE"));
        if (file.isFile()) {
            System.out.println("A file named Example exist");
        } else if (file.isDirectory()) {
            System.out.println("A directory named Example exist") {

        }

        ArrayList<Integer> evenNumber = new ArrayList<>();
        int evenValue = 2;

        while(evenValue < 100) {
            evenNumber.add(evenValue);
            evenValue += 2;
        }

        int[] evenArray = evenNumber.stream().mapToInt(Integer::intValue).toArray();

        int evenSum = 0;
        BigInteger evenProduct = BigInteger.ONE;
        // int evenProduct = 1; overflows silently hence cannot be used

        for(int e: evenArray) {
            evenSum += e;
            //evenProduct *= e;
            evenProduct = evenProduct.multiply(BigInteger.valueOf(e));
        }

        double evenAverage = (double) evenSum / evenArray.length;

        System.out.println("The sum of all even numbers below 100 is: " + evenSum);
        System.out.println("The product of even numbers below 100 is: " + evenProduct);
        System.out.println("The average of even numbers below 100 is: " + evenAverage);


        //odd numbers

        int oddSum = 0;
        BigInteger oddProduct = BigInteger.ONE;
        // int oddProduct = 1;

        int[] oddArray = IntStream.iterate(1, s -> s < 100, s -> s + 2).toArray();

        for(int o: oddArray) {
            oddSum += o;
            oddProduct = oddProduct.multiply(BigInteger.valueOf(o));
            // oddProduct += oddProduct'
        }
        double oddAverage = (double) oddSum / oddArray.length;

        System.out.println("The sum of all odd numbers below 100 is: " + oddSum);
        System.out.println("The product of odd numbers below 100 is: " + oddProduct);
        System.out.println("The average of odd numbers below 100 is: " + oddAverage);
    
    }
}