package methodoveriding.org;
//child class
public class SBI extends Bank {

	public void getInterest(String a) {
		System.out.println("SBI Interest Rate is:"+" "+a);
        super.getInterest("7.5%");
	}

}
