import java.util.Scanner;

class SumOfElements{
	public static void main(String args[]){
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int[] nums = new int[n];
		int sum = 0;
		
		System.out.print("Enter the " + n + " numbers: ");
		for(int i = 0; i < n; i++){
			nums[i] = sc.nextInt();
		}
		
		for(int num: nums){
			sum+=num;
		}
		System.out.print("The sum of all Elements is: " + sum);
		
	}
}