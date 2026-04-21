package ForLoop;

public class Rev {
	public static void main(String[] args) {
	int rev=0;	
    int n=123;
	while(n>0) {
    int rem=n%100;
	rev=rev*10+rem;
	n/=100;
	}
	System.out.println(rev);
}
}