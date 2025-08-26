import java.util.Scanner;

class Factorial{
	public static void main(String args[]){
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the Number: ");
		int n = sc.nextInt();
		int fact = 1;
		
		for(int i = n; i > 0; i--){
			fact*=i;
		}
		System.out.print("Factorial of " + n + " is: " + fact);
		
	}
	
		
}