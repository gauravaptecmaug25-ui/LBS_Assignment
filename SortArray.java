import java.util.Scanner;
import java.util.Arrays;

class SortArray{
	public static void main(String args[]){
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int[] nums = new int[n];
		System.out.print("Enter the " + n + " numbers: ");
		for(int i = 0; i < n; i++){
			nums[i] = sc.nextInt();
		}
		
		Arrays.sort(nums);
		
		System.out.print("Sorted Array: ");
		for(int i : nums){
			System.out.print(i + " ");
		}
	}
}