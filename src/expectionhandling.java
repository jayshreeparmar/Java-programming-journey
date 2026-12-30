
import java.util.Scanner;
import java.util.Arrays;
public class expectionhandling {
    public static void main(String[] args){
        // try - catch
        int[] marks={97, 98,76,88};
        try{
            System.out.println(marks[4]);

        } catch(Exception exception) {
            //do something after catching
        }
        System.out.println("The student name is jayshree");
    }
}
