//WAP to find LCM of given number

package programs;
import java.util.Scanner;
public class LCM {

	public static void main(String[] args) {
				Scanner scn=new Scanner(System.in);
				System.out.print("Enter 1st number : ");
				int a=scn.nextInt();
				System.out.print("Enter 2nd number : ");
				int b=scn.nextInt();
				System.out.println(Maxi(a,b));
	}
	public static String Maxi(int a, int b) {
				
				int max=a>b?a:b;
				while(true) {
				if(max % a == 0 && max % b == 0) {
					return "LCM of" + a + "and" + b + "is"+ max;
					
				}
				max++;
				}
		}

		// TODO Auto-generated method stub

}


