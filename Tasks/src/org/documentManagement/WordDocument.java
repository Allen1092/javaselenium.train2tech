package org.documentManagement;

public class WordDocument implements Document {

	@Override
	public void generate() {
		System.out.println("Word Document Generated");
		
	}
public static void main(String[] args) {
	WordDocument wd = new WordDocument();
	wd.generate();
}
}
