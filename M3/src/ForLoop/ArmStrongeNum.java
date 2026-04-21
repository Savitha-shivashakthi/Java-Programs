//to print given number is ArmStronge Number or not
//
package ForLoop;

import java.util.Scanner;

public class ArmStrongeNum {
	public static void main(String[] args){
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter a number : ");
		int n=sc.nextInt();
		if(isStrongeNum(n)){
			System.out.println("it is Armstronge Number");
		}	else {
			System.out.println("it is not Armstronge Number");
		}
	}
	private static boolean isStrongeNum(int n) {
		int sum=0, count=0;
		int temp=n;
		while(n>0) {			
		n=n/10;
		count++;
		}
		
		n=temp;
		while(n>0) {
		int rem=n%10;
		sum+=Math.pow(rem,count);
		
		//or//
		
		//int prod=1;   
		//for(int i=1;i<=count;i++) 
		//	prod=prod*rem;
		//sum=sum+prod;
		
		
		n=n/10;
		}
		return sum==temp;		
	}
	
}

//assignment
//to check is magic num or not 
//to check given number is a happy number or not
//sum is 1 is happy number
//sum is 4 is not happy number


