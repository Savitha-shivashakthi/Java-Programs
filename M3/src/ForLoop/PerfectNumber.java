
package ForLoop;

import java.util.Scanner;

public class PerfectNumber {
	public static void main(String[] args){
	Scanner sc=new Scanner(System.in);
	System.out.print("Enter a number : ");
	int n=sc.nextInt();
	if(perfectOrNot(n)){
		System.out.println("it is Perfect number");
	}else {
		System.out.println("it is not Perfect number");
	}
	}
	public static boolean perfectOrNot(int n) {
	 
	int sum=0;	
	for(int i=1;i<n;i++) {
    if(n%i==0) {
    	sum=sum+i;
       
	}
	}
    return sum==n;
	}
	

}
