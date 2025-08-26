import java.util.Scanner;

class PrintAllNames{
	public static void main(String args[]){
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		sc.nextLine();
		String[] names = new String[n];
		System.out.print("Enter the " + n + " names: ");
		
		for(int i = 0; i < n; i++){
			names[i] = sc.nextLine();
		}
		
		System.out.println();
		for(String name: names){
			System.out.println(name);
		}
	}		
}