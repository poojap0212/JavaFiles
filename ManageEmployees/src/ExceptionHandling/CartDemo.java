package ExceptionHandling;

public class CartDemo {
	
	
	public static void main(String args[]) {
		Cart cd= new Cart();
		
		try {
			cd.addproducts(2);
			cd.addproducts(6);
		}
		catch(MaximumProductsLimitExceededException e){
			System.out.println(e);
		}
	}
}
