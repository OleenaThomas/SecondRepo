package StringTheory;

public class StringStudy {

	public static void main(String[] args) {

		// String is immutable
		String x="Hello"; 
		x.concat(" World");
		System.out.println(x);
		
		// String is mutable
		StringBuilder y=new StringBuilder("Hello");
		y.append(" World").append("!");
		System.out.println(y);
		
		// Mutable string converted to immutable
		String z=y.toString();
		System.out.println(z);
		y.append(" Testing").append("!");
		System.out.println(y);
		
		// StringBuffer
		StringBuffer sb=new StringBuffer("Hello Java ");
		System.out.println(sb);
		System.out.println(sb.append("Program").reverse());
		System.out.println(sb);
	}

}
