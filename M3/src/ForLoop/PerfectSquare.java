//to check it is perfect square or not
//4->2*2=4 it is PSq

package ForLoop;

import java.util.Scanner;
public class PerfectSquare {
	public static void main(String[] args){
	Scanner sc=new Scanner(System.in);
	System.out.print("Enter a number : ");
	int n=sc.nextInt();
	System.out.println(perfectSq(n));
}
public static String perfectSq(int n) {
	for(int i=1;i<=n/2;i++){
	if(i * i == n)
	return "perfect square is : " +i;
	}
	return "there is no perfect square for the given number";
	}
}
