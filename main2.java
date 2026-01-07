import java.util.Scanner; 

class main2 {
    public static void main2(String[] args) {
        try{
        Scanner sc = new Scanner(System.in);
        System.err.println("Enter two numbers");
        int x = sc.nextInt();
        int y = sc.nextInt();
        int z = x/y;
        System.err.println("Result: " + z);
    }
    catch(ArithmeticException e){
        System.out.println("Error:" + e.toString());
    }
    finally {
        System.err.println("This will execute no matter what.");
    }

    System.err.println("Execution completed.");
    }
}