public class file {
    public static void main(String[] args) {
        try {
            int a = 10;
            int b = 0;

            int results = a/b;
        }
        catch(Throwable t) {
            System.out.println(t.getMessage());
            System.out.println(t.toString());
            t.printStackTrace();
            System.out.println(t.getMessage());
            System.out.println(t.getCause());
           // System.out.println(t.toString);
        }
    }
}