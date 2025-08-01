package javaprj.studentmanagement;

public class Demoinhertiance extends Payment {
	

	@Override
	int googlepay(int amount) {
		// TODO Auto-generated method stub
		return super.googlepay(amount);
	}

	public static void main(String[] args) {
		Demoinhertiance p=new Demoinhertiance();
		System.out.println(p.googlepay(500));
	}

}
