public class stringconcept {
    public static void main(String[] args){
        //charAT

        String name = "Jayshree";// position find karne ke liye use hota he.
        System.out.println(name.charAt(1)); //indexing start from zero
        // length
        System.out.println(name.length());
        //replace
        String name2 = name.replace('y', 'i'); // string are immutable if you want to change it you want to make new string.
        System.out.println(name2);
        //substring
        System.out.println((name.substring(0,3)));// but 3 will not include it will print till 0 , 1 ,2
    }
}
