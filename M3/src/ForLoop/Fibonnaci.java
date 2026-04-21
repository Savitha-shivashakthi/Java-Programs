//to print fibonnaci series from the given number

package ForLoop;

public class Fibonnaci {
	public static void main(String[] args) {
	int a=0;
	int b=1;
	int n=6;
	int c=0;
	for(int i=0;i<n;i++) {
		System.out.println(a);
		c=a+b;
		a=b;
		b=c;
	}
	}
}
