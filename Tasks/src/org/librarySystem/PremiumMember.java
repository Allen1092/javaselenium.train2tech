package org.librarySystem;

public class PremiumMember extends LibraryMember {
private void membershipFee(int fee, double discount) {
	double disfee = (fee*discount);
	double finfee = (fee-disfee);
	System.out.println("Final Membership fee is:"+" "+finfee);

}
public static void main(String[] args) {
	PremiumMember p = new PremiumMember();
	p.memberid();
	p.name();
	p.membershipFee(500, 0.1);
}
}
