import java.util.Scanner;



public class ReverseString {


    public static String reverseString(String s) {
        StringBuilder reversed = new StringBuilder();


        for (int i = s.length() - 1; i >= 0; i--) {
            reversed.append(s.charAt(i));
        }

        return reversed.toString();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);


        System.out.print("Enter a string: ");
        String input = sc.nextLine();

        String result = reverseString(input);
        System.out.println("Reversed string: " + result);

        sc.close();
    }
}
