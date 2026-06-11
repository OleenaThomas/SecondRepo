package StringTheory;

public class StringBuilderMethods {

	public static void main(String[] args) {
		StringBuilder name=new StringBuilder("John");
		System.out.println(name.insert(0,"Hello"));
		System.out.println(name);
		System.out.println(name.delete(0, 2));
		System.out.println(name.append(" New String"));
		System.out.println(name.replace(0,3,"hi"));
		System.out.println(name.reverse());
		System.out.println(name.toString().toLowerCase());
		
		StringBuffer sb=new StringBuffer("Buffering");
		System.out.println(sb.insert(0,"Hello "));
		System.out.println(sb.toString().toUpperCase());
	}

}
