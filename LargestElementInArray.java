import java.util.Scanner;

class LargestElementInArray{
	public static void main(String args[]){
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int[] nums = new int[n];
		System.out.print("Enter the " + n + " numbers: ");
		for(int i = 0; i < n; i++){
			nums[i] = sc.nextInt();
		}
		
		System.out.print("The largest element is: " + largestElement(nums));
		
	}
	
	public static int largestElement(int[] arr){
		int max = arr[0];
		
		for(int i = 0; i < arr.length; i++){
			if(max < arr[i]){
				max = arr[i];
			} 
		}
		
		return max;
	}
}