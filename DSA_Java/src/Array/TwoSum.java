package Array;

public class TwoSum {
	
	public static void main(String[] args) {
		
		int[] nums = new int[]{2, 7, 11, 15};
		int target = 9;
		
		int[] res = twoSum(nums, target);
		for(int a : res)
			System.out.println(a);
	}
	
	public static int[] twoSum(int[] nums, int target) {
		
		// brute force
		
		int index = 0;
		while (index < nums.length) {
			int a = nums[index];
			int dex = index + 1;

			while (dex < nums.length) {
				int b = nums[dex];
				if (a + b == target) {
					int[] arr = { index, dex };
					return arr;
				} else {
					dex++;
					continue;
				}
			}
			index++;
		}
		int[] cold = { 0, 0 };
		return cold;
		
	}

}
