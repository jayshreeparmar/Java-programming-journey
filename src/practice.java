import java.util.Scanner;

public class practice {
    public static String[] changeElement(String[] arr, int index, String newElement) {
        // Write code here
        arr [index]= newElement;

        return arr;
    }

    public static void main (String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter array here: ");
        String textArray = scanner.nextLine();
        System.out.println("Enter position: ");
        int index = scanner.nextInt();
        System.out.println("Enter want change you want: ");
        scanner.nextLine();
        String newElement = scanner.nextLine();
        String[] arr = textArray.split(",");
        String[] modifiedArr = changeElement(arr, index, newElement);
        for (int i = 0; i < modifiedArr.length; i++) {
            System.out.print(modifiedArr[i] + " ");
        }
    }

}
