import java.util.Scanner;

class ElementsOfArray{
	public static void main(String args[]){
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int[] nums = new int[n];
		System.out.print("Enter the " + n + " numbers: ");
		for(int i = 0; i < n; i++){
			nums[i] = sc.nextInt();
		}
		
		for(int num: nums){
			System.out.print(num + " ");
		}
	}
}
		