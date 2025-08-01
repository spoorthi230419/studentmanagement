package javaprj.studentmanagement;

public class Polydemo {

	void f1(int a,int b) 
	 {
		 System.out.println(a+b);
	 }
	 void f1(int a,int b,int c) 
	 {
		 System.out.println(a+b+c);
	 }
	 void f1(int x,double y) {
		 System.out.println(x+y);
		 
	 }
	 public static void main(String[] args) {
		 Polydemo p=new Polydemo();
		 p.f1(10, 45);
		 p.f1(10, 45,78);
	}

}
