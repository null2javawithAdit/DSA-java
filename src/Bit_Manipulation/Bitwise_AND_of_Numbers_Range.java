package Bit_Manipulation;

public class Bitwise_AND_of_Numbers_Range {
	
	public static void main(String[] args) {
		
		int left = 1, right = Integer.MAX_VALUE;
		int res = rangeBitwiseAnd(left, right);
		System.out.println(res);
	}
	
	/**
	 * what question want?
	 * given left and right is range, both include
	 * i.e left 5, right 7
	 *     to find: 5 & 6 & 7 -> 4 (simply return this)
	 * 
	 * brute force Approach is:
	 *       get all the value one by one and use every time
	 *       And Bitwise operator 
	 *       i.e 5 & 6 -> 4
	 *           4 & 7 -> 4
	 * by this approach we can get simply but it takes lot of time 
	 * when, left = 1 , right = 2147483647.
	 * 
	 * @param left
	 * @param right
	 * @return Integer value
	 */

	public static int rangeBitwiseAnd(int left, int right) {
		
		if(left == 0 & right == 0)
			return 0;
		
		int res = -45;
		while(left<right) {
			if(res == -45)
			res = left&left+1;
			else
				res = res&left;
			left ++;
		}
		return res;
	}
}
