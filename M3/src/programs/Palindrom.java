package programs;

public class Palindrom {
	public static void main(String[] args){
	int num=121;
	int rev=0;
	while(num>0) {
		int rem=num%10; // fetch last digit
	    rev=rev*10+rem;
		num=num/10; // remove last digit 
	}
	if(num==rev) {
		System.out.println("it is palindrom");
	}else {
		System.out.println("it is not palindrom");
	}
			
	}

}

