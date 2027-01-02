package Bit_Manipulation;

public class HammingDistance {
	
	public static void main(String[] args) {
		int x = 1, y = 4;
		int res = hammingDistance(x, y);
		System.out.println(res);
		
	}
	
	/**
	 * What Question want?
	 * given value   bit representation
	 *      1     ->      0 0 0 1 
	 *      4     ->      0 1 0 0
	 *                    0 1 0 1 -> 1+1 = 2
	 *                    return that 2.
	 *                    
	 * A bit operator name is XOR(^) this will do exactly what we want
	 * So, after XOR we get a number that is a number,
	 * for this question, given 1,4 then we get 5 in bitres and sum of 1's of 5 bit representation
	 * 5 -> 0 1 0 1 sum will 2.  
	 * @param x
	 * @param y
	 * @return integer value
	 */
	
	public static int hammingDistance(int x, int y) {

		int bitres = x^y, res = 0;
		while(bitres != 0) {
			res += bitres%2;
			bitres = bitres/2;
		}
		return res;
	}

}
