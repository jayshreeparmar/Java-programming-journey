import java.util.Scanner;
public class ifstatement {
    public static void main(String[] args){
        // to check num is positive
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter a number");
        float num = scan.nextFloat();
        if(num>0){
            System.out.println(num +" is positive");
        }else{
            System.out.println("Nothing");
        }

    }
}
