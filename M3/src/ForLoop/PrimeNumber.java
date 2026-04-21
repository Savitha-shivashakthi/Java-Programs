////to check given number is prime number or not

package ForLoop;

import java.util.Scanner;

public class PrimeNumber {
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
	int count=0;	
	for(int i=1;i<=n;i++) {
    if(n%i==0) {
    count++;
	}
	}
    return count==2;
	}

}
