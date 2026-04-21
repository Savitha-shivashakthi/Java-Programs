package ForLoop;

import java.util.Scanner;

public class StrongeNumber {	
		public static void main(String[] args){
			Scanner sc=new Scanner(System.in);
			System.out.print("Enter a number : ");
			int n=sc.nextInt();
			if(isStrongeNum(n)){
				System.out.println("it is Stronge Number");
			}	else {
				System.out.println("it is not Stronge Number");
			}
		}
		private static boolean isStrongeNum(int n) {
			int sum=0;
			int temp=n;
			while(n>0) {
			int rem=n%10;
			int fact=1;
			for(int i=rem;i>=1;i--) 
				fact=fact*i;
			
			sum=sum+fact;
			n=n/10;
			}
			return sum==temp;		
		}
}
