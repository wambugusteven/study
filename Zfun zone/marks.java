import java.util.Scanner;

public class marks {
    public static void main(String[] args) {
         int count = 8;
        int[] number = new int[count];
       
        Scanner scanner = new Scanner(System.in);

        for(int i = 0; i < count; i++) {
            boolean valid = false;

            while(!valid) {
                System.out.println("Enter marks" + (i + 1) + " of" + count + ";");
                try {
                    number[i] = Integer.parseInt(scanner.nextLine().trim());
                    valid = true;
                } catch(NumberFormatException e) {
                    System.out.println("That's not a whole number, try again.");
                }
            }
        }

        scanner.close();

       int  sum = 0;
        int product = 1;

        for(int n: number) {
            sum += n;
            product *= n;
        }
        double average =  product/count;

        System.out.println("The sum of the number entered is: " + sum);
        System.out.println("The product of the number entered is: " + product);
        System.out.println("The average of the number entered is: " + average);

    }
}