package javaprj.studentmanagement;

import java.util.HashSet;
import java.util.LinkedHashSet;

public class DemoHashSet {

	public static void main(String[] args) {
		HashSet<String> str=new HashSet<String>();
		str.add("Joe");
		str.add("Bob");
		str.add("Mahek");
		str.add("Rahul");
		str.add("Joe");
		System.out.println(str);
	}
	public static void main1(String[] args) {
	LinkedHashSet<String> str=new LinkedHashSet();
	str.add("Joe");
	str.add("Bob");
	str.add("Mahek");
	str.add("Rahul");
	str.add("Joe");
	System.out.println(str);
}
}
