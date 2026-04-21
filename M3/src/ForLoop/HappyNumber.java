package ForLoop;
import java.util.Scanner;
public class HappyNumber {
		public static void main(String[] args){
			Scanner sc=new Scanner(System.in);
			System.out.print("Enter a number : ");
			int n=sc.nextInt();
			if(ishappyNum(n)){
				System.out.println("it is Happy Number");
			}	else {
				System.out.println("it is not Happy Number");
			}
		}
		private static boolean ishappyNum(int n) {
		int temp=1;
	    int sum=0;
		while(n>0) {
		int rem=n%10;
		int prod=1;   
		for(int i=1;i<=rem;i++) 
			prod=prod*rem;
		sum=sum+prod;
		n=n/10;
		//sum+=Math.pow(rem,2);
		}
		return sum==temp;
	}
	}


