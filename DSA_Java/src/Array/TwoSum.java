package Array;

import java.util.HashMap;
import java.util.Map;

public class TwoSum {

	public static void main(String[] args) {

		int[] nums = new int[] { -7, 7, 11, 0 };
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

}
