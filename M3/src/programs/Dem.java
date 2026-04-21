//WAP to reverse of the given number

package programs;
import java.util.Scanner;
public class Dem {
	public static void main(String[] args){
	Scanner sc=new Scanner(System.in);
	System.out.print("Enter a number : ");
	int num=sc.nextInt();
	int rev=0;
	while(num>0) {
		int rem=num%10; // fetch last digit
	    rev=(rev*10)+rem;
		num=num/10; // remove last digit 
	}
	System.out.println(rev);
	}
}


