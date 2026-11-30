package org.company;

public class CompanyInfo {
	
	private void companyName() {
		System.out.println("Train2Tech");
	}
	
	private void companyId() {
		System.out.println("001");
	}
    private void companyAddress() {
		System.out.println("pallikaranai");
	}
	public static void main(String[] args) {
		CompanyInfo details = new CompanyInfo();
		
		details.companyName();
		details.companyId();
		details.companyAddress();
				
	}

}
