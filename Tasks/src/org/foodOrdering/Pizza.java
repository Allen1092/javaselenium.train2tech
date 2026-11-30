package org.foodOrdering;

public class Pizza implements FoodItem {

	@Override
	public void prepareFood() {
		System.out.println("Pizza is Ready");
		
	}
	public static void main(String[] args) {
		Pizza b = new Pizza();
		b.prepareFood();
	}
}

