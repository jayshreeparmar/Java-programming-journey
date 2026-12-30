public class casting {
    public static void main(String[] args ){
        // changing one data type to another.
        double price= 100.00;
        double finalPrice= price + 18; // int value can be added in double because double
        // have more byte than int but double cannot be written in int.
        // java allow it is called as implict casting
        System.out.println(finalPrice);

        //Explicit casting , but some data can lose.
        int p = 100;
        int fp = p + (int)18.18;
        System.out.println(fp);
        // we cannot convert string it only available for numbers


    }
}
