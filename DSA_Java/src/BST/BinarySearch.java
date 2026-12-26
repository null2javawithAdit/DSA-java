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
		
		// taking Binary Search for effective code.
        
		int start = 0;
        int end = nums.length -1;
        while(start <= end){
            int mid = start + (end - start)/2;
            if(nums[mid] == target)
            return mid;
            else if(nums[mid] > target)
            end = mid-1;
            else
            start = mid+1;
        }
        
        return -1;

    }

}
