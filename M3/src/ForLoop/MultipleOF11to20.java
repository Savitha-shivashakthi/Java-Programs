// to print multiple of 11 to 20
package ForLoop;

import java.util.Scanner;

public class MultipleOF11to20 {
	public static void main(String[] args){
	Scanner sc=new Scanner(System.in);
	System.out.print("Enter a number : ");
	int n=sc.nextInt();
	for(int i=11;i<=20;i++){   // if there is a range the we have add for loop upside
	for(int j=1;j<=10;j++){
		System.out.println(i + " * " + j + " = " +i*j);
	}
	System.out.println("------------------------------------");
	}
	}
}
