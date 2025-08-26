import java.util.Scanner;

class CountPositiveNegativeNumbers{
	public static void main(String args[]){
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int[] nums = new int[n];
		System.out.print("Enter the " + n + " numbers: ");
		
		for(int i = 0; i < n; i++){
			nums[i] = sc.nextInt();
		}
		
		CountNumbers(nums);
		
		
	}
	
	public static void CountNumbers(int[] arr){
		int countPos = 0;
		int countNeg = 0;
		
		for (int i = 0; i < arr.length; i++){
			if(arr[i] < 0){
				countNeg++;
			}else if(arr[i] > 0){
				countPos++;
			}		
		}
		
		System.out.println("Positive Numbers: " + countPos);
		System.out.println("Negative Numbers: " + countNeg);
	}
}