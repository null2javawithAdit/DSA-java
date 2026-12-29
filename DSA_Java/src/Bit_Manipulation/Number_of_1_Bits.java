package Bit_Manipulation;

public class Number_of_1_Bits {
	
	public static void main(String[] args) {
		
		int n = 5;
		int res = hammingWeight(n);
		System.out.println(res);
		
	}
	
	public static int hammingWeight(int n) {

        int sum = 0;
        while(n>0){
            sum += n%2;
            n /= 2;
        }
        return sum;
    }

	/*
	 Hamming Weight: 
	 The number of symbols that are different from the zero-symbol.
	 i.e 
	    1000010 -> 2
	    0000010 -> 1
	    0000000 -> 0
	    5670987 -> 6
	    
	 Basically means count of non zeros number.
	 
	 My Approach to count it.
	 summation remainder of given number and then dividing it by 2.
	 
	 */
	
}
