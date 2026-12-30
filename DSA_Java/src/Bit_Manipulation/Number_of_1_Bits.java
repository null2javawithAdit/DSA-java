package Bit_Manipulation;

public class Number_of_1_Bits {
	
	public static void main(String[] args) {
		
		int n = 5;
		int res = hammingWeight(n);
		System.out.println(res);
		
	}
	
	public static int hammingWeight(int n) {
		
		
		int count = 0;

        while(n != 0) {
            n = n & (n - 1);
            count++;
        }

        return count;
		
		
/*
        int sum = 0;
        while(n>0){
            sum += n%2;
            n /= 2;
        }
        return sum;
        */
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
	 
	 My old Approach is Quite good But,
	 I learnt about Brian Kernighan's Algorithm, to solve this question
	 
	 By this we can directly remove 1 Bit from rightmost side, and count it.
	 i.e 13 -> 1101
	     remove last 1 from it
	     it become 1100
	     remove again
	     it become 1000
	     and at last
	     it become 0000
	     
	     and we get count 3.
	 
	 */
	
}
