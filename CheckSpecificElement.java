import java.util.*;

class CheckSpecificElement{
	public static void main(String args[]){
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		Integer[] nums = new Integer[n];
		System.out.print("Enter the " + n + " integers: ");
		for(int i = 0; i < n; i++){
			nums[i] = sc.nextInt();
		}
		
		System.out.print("Enter the number to search: ");
		int element = sc.nextInt();
		
		if(Arrays.asList(nums).contains(element)){
			System.out.print("Found");
		}else{
			System.out.print("Not Found");
		}
		
	}
}