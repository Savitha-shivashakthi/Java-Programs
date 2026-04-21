//WAP to convert Decimal to Binary

package programs;

import java.util.Scanner;

public class DecToBin {
	public static void main(String[] args) {
		Scanner scn=new Scanner(System.in);
		int bin=0;
		int dec=10;
		int pow=1;
		while(dec>0) {
				bin+=(dec%2)*pow;
				dec/=2;
				pow*=10;
		}
		System.out.println(bin);
	}

}
