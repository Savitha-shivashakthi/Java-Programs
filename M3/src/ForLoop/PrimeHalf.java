//to prime or not and check it is positive or not
package ForLoop;

import java.util.Scanner;

public class PrimeHalf {
	public static void main(String[] args){
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter a number : ");
		int n=sc.nextInt();
		if(primeOrNot(n)){
			System.out.println("it is Prime");
		}else {
			System.out.println("it is not Prime");
		}
		}
		public static boolean primeOrNot(int n) {
		if(n<=0) {
			return false;
		}else {
			for(int i=2;i<n;i++) {
			    if(n%i==0) 
			    return false;
				}
			    return true;
		}

		}

}
