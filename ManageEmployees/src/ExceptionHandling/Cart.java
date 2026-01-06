package ExceptionHandling;

public class Cart {
	
	//public void addproducts() {}
	private static final int max_products=5;
	
	public void addproducts(int products) throws MaximumProductsLimitExceededException{
		if (products>max_products) {
			throw new MaximumProductsLimitExceededException("cant add more products");
		}
		else {
			System.out.println("add more things");
		}
	}
	
}
