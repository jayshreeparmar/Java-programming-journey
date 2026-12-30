
import java.util.Scanner;
public class ifelse {
    public static void main(String[] args){
        // password checker
        Scanner pass= new Scanner(System.in);
        System.out.print("Enter a strong password to check: ");
        int password = pass.nextInt();
        if(password >= 8){
            System.out.println("Valid password");
        } else{
            System.out.println("Invalid Password length should be greater then 8");
        }
    }
}
