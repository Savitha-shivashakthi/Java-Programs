package programs;

public class Reverse {
	public static void main(String[] args){
	int num=321;
	int rev=0;
	while(num>0) {
		int rem=num%10; // fetch last digit
	    rev=rev*10+rem;
		num=num/10; // remove last digit 
	}
	System.out.println(rev);
	}
}


          