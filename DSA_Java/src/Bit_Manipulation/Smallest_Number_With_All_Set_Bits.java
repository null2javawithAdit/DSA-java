package Bit_Manipulation;

public class Smallest_Number_With_All_Set_Bits {
	
	public static void main(String[] args) {
		
		int n = 5;
		int res = smallestNumber(n);
		System.out.println(res);
	}
	
	public static int smallestNumber(int n) {
        int x = 1;
        while(x<n){
            x = 2*x+1;
        }
        return x;
    }
	
	/*
	 
	 LeetCode Question Number 3370
	 In this question we have to find a number having All 1s binary numbers,
	 that is greater than or equal to given number.
	 
	 So, to calculate it we use like that numbers that having all 1s binary number
	 
	 i.e 1,3,7,15,21,etc 
	 all have a common difference is 2*n+1, where n is current number.
	 i.e,
	     2*1+1 = 3
	     2*3+1 = 7... and so on.
	 
	 */

}
