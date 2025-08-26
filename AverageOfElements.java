import java.util.Scanner;

class AverageOfElements{
	public static void main(String args[]){
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int[] nums = new int[n];
		System.out.print("Enter the " + n + " numbers: ");
		for(int i = 0; i < n; i++){
			nums[i] = sc.nextInt();
		}
		
		double avg = calSum(nums)/n;
		
		System.out.print("The average of elements is: " + avg);
		
	}
	
	public static int calSum(int[] arr){
		int sum = 0;
		
		for(int i = 0; i < arr.length; i++){
			sum += arr[i];
		}
		
		return sum;
	}
}