package ForLoop;

public class FiboOfNthnumber {
	public static void main(String[] args) {
	int a=0;
	int b=1;
	int n=4;
	int c=0;
	for(int i=0;i<n;i++) {
		if(i==n) {
		c=a+b;
		a=b;
		b=c;
	}
		System.out.println(a);
	}
	}
}
