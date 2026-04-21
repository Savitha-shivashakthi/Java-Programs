//to swap given number with using temp and swap the given number without using third variable

package ForLoop;
import java.util.Scanner;
public class Swap {
	public static void main(String[] args){
	Scanner sc=new Scanner(System.in);	
	System.out.print("Enter a value : ");
	int a=sc.nextInt();
	System.out.print("Enter b value : ");
	int b=sc.nextInt();
	int temp;
	
	
	//with using third variable
	temp=a;
	a=b;
	b=temp;
	
	//(OR)
	
	//without using third variable
	a=a+b;
	b=a-b;
	a=a-b;
	
	//with using exponent
	a=a^b;
	b=a^b;
	a=a^b;
	
	System.out.println(" a ==> " + a);
	System.out.println(" b ==> " + b);
	}
	

}
