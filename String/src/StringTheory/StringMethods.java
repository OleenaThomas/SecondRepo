package StringTheory;

public class StringMethods {

	public static void main(String[] args) {
		String s="Hello";
		System.out.println(s.charAt(0));
		System.out.println(s.length());
		System.out.println(s.isEmpty());
		
		String a="World";
		System.out.println(s.concat(a));
		System.out.println(s.equals(a));
		System.out.println(s.equalsIgnoreCase(a));
		System.out.println(s.toUpperCase());
		System.out.println(s.toLowerCase());
	}

}
