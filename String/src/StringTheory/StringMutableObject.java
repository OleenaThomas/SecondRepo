package StringTheory;

public class StringMutableObject {

	public static void main(String[] args) {
		StringBuilder x=new StringBuilder(" ");
		for(int i=0;i<5;i++) {
			x.append(" hello");
		}
		System.out.println(x);
	}

}
