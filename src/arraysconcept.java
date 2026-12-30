import java.sql.SQLOutput;
import java .util.Arrays; //pakage
public class arraysconcept {
    public static void main(String[] args){
        int[] marks = new int[3];
        marks[0]= 99;
        marks[1]=89;
        marks[2]= 67;
        System.out.println(marks[2]);
        System.out.println(marks[0]);
        System.out.println(marks[1]);

        // to print lenth of array
        System.out.println("Length of the string is: "+marks.length);

        //sort sort= arrange in ascending order.
        System.out.println( "before sort  "+marks[0]);
        Arrays.sort(marks);
        System.out.println("After sort "+marks[0]);


        // if there is no value to variables then it will give null
        int[] subjects = new int[3];

        System.out.println(subjects[2]);

        //with boolean
        boolean[] sub= new boolean[3];// true or false

        System.out.println(sub[1]);

        // if already know value of array
        int[] percentage ={76, 89,98,90,87};  // 1D array

        int[][] finalpercentage={{76, 89,98,90,87}, {45,66,77,88}}; //2D
        System.out.println(finalpercentage);
        System.out.println(finalpercentage[81][2]);
    }
}
