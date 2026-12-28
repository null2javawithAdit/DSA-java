package Array;

import java.util.HashMap;
import java.util.Map;

public class TwoSum {

	public static void main(String[] args) {

		int[] nums = new int[] { -7, 7, 11, 0 }; // it will handle all test cases like 
		                                         // if nums contains two zeroes i.e 0, 3, 5, 0. and target for 0 OR 
		                                         // if nums contains negative number i.e -4, 9, 11, 4. and target for 0
		int target = 0;

		int[] res = twoSum(nums, target);
		for (int a : res)
			System.out.println(a);
	}

	public static int[] twoSum(int[] nums, int target) {

		// Optimized code.
		int[] res = {0,0};
		Map<Integer, Integer> map = new HashMap<Integer, Integer>();
		for(int i = 0, j =0; i<nums.length; i++) { 
			int krent = nums[i];
			int req = target - krent;
			
			if(map.containsKey(req)){
				res[0] = map.get(req);
				res[1] = i; break;
			}else {
				map.put(krent, j);
				j++;
			}
		}
		return res;
	}


	/*
	let's take nums is 2, 7, 8, 11 and target is 9.

	for 1st iteration:
	current number is 2, and required number is 7.

	is 7 contain in map? NO
	SO, add current number in it.

	for 2nd iteration:
	current number is 7, and required number is 2.

	is 2 contain in map? YES
	So, its index is 0, and current index is 1.
	return 0,1.
	*/
	
}
