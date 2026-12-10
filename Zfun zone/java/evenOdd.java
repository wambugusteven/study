import java.util.ArrayList;
import java.util.stream.IntStream;

public Class evenOdd {
    public static void main(String[] args) {

        ArrayList<Integer> evenNumber = new ArrayList<>();
        int evenValue = 1;

        while(evenValue < 100) {
            evenNumber.add(evenValue);
            evenValue += 2;
        }

        int[] evenArray = evenNumber.stream().mapToInt(Integer::intvalue).toArray();

        int evenSum = 0;
        int evenProduct = 1;

        for(int e: evenArray) {
            evenSum += e;
            evenProduct *= e;
        }

        double evenAverage = (double) evenSum / evenArray.length;

        System.out.println("The sum of all even numbers below 100 is: " + evenSum);
        System.out.println("The product of even numbers below 100 is: " + evenProduct);
        System.out.println("The average of even numbers below 100 is: " + evenAverage);
    
    }
}