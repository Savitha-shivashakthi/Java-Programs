package ForLoop;
import java.util.Scanner;
public class NumSq {	
	public static void main(String[] args){
	Scanner sc=new Scanner(System.in);
	System.out.print("Enter a number : ");
	int n=sc.nextInt();
	System.out.print("Enter a power number : ");
	int pow=sc.nextInt();
	int prod=1;   
	for(int i=1;i<=pow;i++) 
		prod=prod*n;
		
	System.out.println(prod);
	}
}

