package BST;

public class BinarySearch {

	public static void main(String[] args) {

		// find is target is present in nums or not 

		int[] nums = new int[] { -1, 0, 3, 5, 9, 12 };
		int target = 9;
		
		int res = search(nums, target);
		System.out.println(res);

	}

	public static int search(int[] nums, int target) {
        
        for(int i = 0; i<nums.length; i++) {
        	
        	if(nums[i] == target)
        		return i;
        	
        }
        
        return -1;

    }

}
