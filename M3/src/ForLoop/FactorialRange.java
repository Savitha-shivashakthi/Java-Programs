//to find factorial range b/w 2! to 6!
package ForLoop;
public class FactorialRange {
		public static void main(String[] args){
		for(int i=2;i<=6;i++) {
			int fact=1;
		 for(int j=i;j>=1;j--) {
			fact=fact*j;
		}
		System.out.println(i+ " ! -----> " + fact);
	}

}
}
