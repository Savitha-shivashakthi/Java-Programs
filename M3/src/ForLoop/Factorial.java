// to find the factorial for the given number
//5!-->5*4*3*2*1=120
package ForLoop;

import java.util.Scanner;

public class Factorial {	
	public static void main(String[] args){
	Scanner sc=new Scanner(System.in);
	System.out.print("Enter a number : ");
	int n=sc.nextInt();
	int fact=1;
		for(int i=4;i>=1;i--) {
			fact=fact*i;
		}
		System.out.println(fact);
	}
}
