//WAP to convert Binary to Decimal 

package programs;

import java.util.Scanner;

public class BinToDec {
	public static void main(String[] args) {
		Scanner scn=new Scanner(System.in);
		int bin=1010;
		int dec=0;
		int pow=1;
		while(bin>0) {
				dec+=(bin%10)*pow;
				bin/=10;
				pow*=2;
		}
		System.out.println(dec);
	}
	
}
