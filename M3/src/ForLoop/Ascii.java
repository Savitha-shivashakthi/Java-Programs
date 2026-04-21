package ForLoop;

public class Ascii {
	public static void main(String[] args){
		for(char ch='A';(ch>='A'&& ch<='z');ch++){
			if(ch>='A' && ch<='Z'|| ch>='a' && ch<='z'){
			System.out.println(ch+"==>"+(int)ch);
		}
		}
	}
}


