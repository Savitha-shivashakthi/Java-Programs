package Patterns;

import java.util.Scanner;

public class Pattern {
	public static void main(String[] args){
	Scanner sc=new Scanner(System.in);	
	System.out.print("Enter a value : ");
	int n=sc.nextInt();
		for(int row=1;row<=n;row++) {
		 for(int col=1;col<=n*2-1;col++) {
			 if(row+col==n+1 || col-row==n-1 )
			  
				 System.out.print("-"+" ");
			 else 
					 System.out.print("*"+" ");
		 }
		 System.out.println();
	    }
	}
			
}
		
//row+col>=n+1 || row+col==n|| row ==col || row<=col || 