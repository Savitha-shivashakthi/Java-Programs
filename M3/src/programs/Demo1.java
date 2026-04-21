package programs;

import java.util.Scanner;

public class Demo1 {
	public static void main(String[] args){
		Scanner sc=new Scanner(System.in);	
		int[] a = {10,30,20,40};
		System.out.print("Enter a element : ");
		int element=sc.nextInt();
		if(linearsearch(a,element)){
			System.out.println("element found");
		}else {
			System.out.println("element not found");
		}
	} 
	public static boolean linearsearch(int[] a, int element) {
		for(int i=0;i<a.length;i++) {
          if(element==a[i]) {
        	  return true;
          }
		}
		return false;
	}
}

