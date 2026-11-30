package methodoveriding.org;
//child class
public class HDFC extends SBI {

	public void getInterest(String a) {
		System.out.println("HDFC Interest Rate is:"+" "+a);
        super.getInterest("7.2%");
	}
	public static void main(String[] args) {
		HDFC h = new HDFC();
		h.getInterest("7 %");
	}
}
