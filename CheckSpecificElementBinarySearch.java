import java.util.*;

class CheckSpecificElementBinarySearch{
	public static void main(String args[]){
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		Integer[] nums = new Integer[n];
		System.out.print("Enter the " + n + " integers: ");
		for(int i = 0; i < n; i++){
			nums[i] = sc.nextInt();
		}
		
		Arrays.sort(nums);
		
		System.out.print("Enter the number to search: ");
		int element = sc.nextInt();
		
		int index = Arrays.binarySearch(nums, element);
		
		if(index >= 0){
			System.out.println("The number " + element + " is found at index " + index);
		}else{
			System.out.println("Not Found");
		}
	}
}