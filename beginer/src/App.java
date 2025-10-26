import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int number = sc.nextInt();
        if(number % 2 == 0 ){
            System.out.println(number + " is a number even");
        } else 
        {
            System.out.println(number + " is a number odd");
        }
    }
}
