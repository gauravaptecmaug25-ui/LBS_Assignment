import java.util.Scanner;

class PalindromeCheck {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String str = sc.nextLine();

        String reversed = new StringBuilder(str).reverse().toString();

        if (str.equalsIgnoreCase(reversed)) {  
            System.out.println("The String " + str + " is a Palindrome");
        } else {
            System.out.println("The String " + str + " is NOT a Palindrome");
        }
    }
}
