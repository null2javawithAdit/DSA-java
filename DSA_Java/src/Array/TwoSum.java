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
		
//		int index = 0;
//		while (index < nums.length) {
//			int a = nums[index];
//			int dex = index + 1;
//
//			while (dex < nums.length) {
//				int b = nums[dex];
//				if (a + b == target) {
//					int[] arr = { index, dex };
//					return arr;
//				} else {
//					dex++;
//					continue;
//				}
//			}
//			index++;
//		}
//		int[] cold = { 0, 0 };
//		return cold;
		
		int[] res = {0,0};
		
		for(int i = 0; i<nums.length; i++) {
			
			int a = target - nums[i];
			if(nums[i] < target) {
				
				for(int j = 0; j<nums.length && j!=i; j++) {
					if(a == nums[j]) {
						res[0] = i; res[1] = j;
						return res;
					}
				}
				
			}
				
			
		}
		return res;
	}

}
