import java.util.function.DoubleToIntFunction;

public class variables {
    // how to add variables
    public static void main(String[] args){
        String name= "Jayshree";
        int age = 18;
        float marks = 90.34f;
        char grade= 'A';
        System.out.println("Name:" + name );
        System.out.println( "Age:" +age);
        System.out.println("Marks: " + marks);
        System.out.println("Grade: " + grade);

        String neioughbour = "Ankit";
        int age_a = 19;
        float marks_a = 80.64f;
        char grade_a= 'B'; // in java char required only single
        System.out.println("Neighbour:" + neioughbour );
        System.out.println( "Age:" +age_a);
        System.out.println("Marks: " + marks_a);
        System.out.println("Grade: " + grade_a);
        String friend= neioughbour;
        System.out.println("Friend:" +friend);
    }
}
