import java.util.Scanner;
public class input {
    public  static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your age: ");
        int age = sc.nextInt();
        System.out.println("Your age is: "+age);

        System.out.print("Enter your percentage: ");
        float per= sc.nextFloat();
        System.out.println("Percentage: "+per);

        System.out.print("Enter your name ");
         String name= sc.next(); // it only print word not sentence
         System.out.println("Hello, "+name);

        System.out.println("Write sentence: ");
        String sentence = sc.nextLine();
        System.out.println(sentence);
    }
}
