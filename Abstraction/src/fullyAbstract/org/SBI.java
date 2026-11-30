package fullyAbstract.org;

public class SBI implements Bank {

	@Override
	public void getInterestRate(double a) {
		System.out.println("Interest Rate is"+" "+a+"%");
		
	}
	public static void main(String[] args) {
		SBI s = new SBI();
		s.getInterestRate(6.5);
	}

}
