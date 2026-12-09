import java.lang.ArithmeticException;
import java,io.FileReader;
import java.io.IOException;

public class file {
    public static void main(String[] args) {

        try {
            int a = 10;
            int b = 0;
            int results = a / b;
            System.out.println(results);
        }
        catch (ArithmeticException e) {
            System.out.println(e.getMessage());         
            System.out.println(e.toString());           
            e.printStackTrace();
            System.out.println(e.getCause());           
        } 
        finally {
           System.out.println("Cleanup runs no matter what");
       }
        
        System.out.println(average(100, 4, "ok"));      
        System.out.println(average(100, 0, "ok"));      
        System.out.println(average(100, 4, null));      
    }

    
    static double average(double total, int count, String msg) {
        double sum = 0;
        try {
            if (msg == null) {
                throw new IllegalStateException();
            }
            if (count == 0) {
                throw new ArithmeticException("count is zero");
            }
            sum = total / count;
        }
        catch (IllegalStateException e) {
            System.out.println("Error: attempt to pass msg == null");
            sum = -1;
        }
        catch (ArithmeticException e) {
            System.out.println("Error: division by zero (count)");
            sum = 0;
        }
        return sum;
    }

    public static void readFile() throws IOException {
        FileReader reader = new FileReader("data.txt");
        reader.close();
    }
}