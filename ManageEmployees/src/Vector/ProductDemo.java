package Vector;

import java.util.Vector;

public class ProductDemo {
	
	public static void main(String args[]) {
		 
		
		Vector<Product>cart=new Vector<>();
		cart.add(new Product("mobile",12000));
		cart.add(new Product("tv",22000));
		cart.add(new Product("ac",35000));
		
		if(cart.isEmpty()) {
			System.out.println("can we help uou in finding what you were looking for?");
			
		}
		else {
			double total=0;
			System.out.println("billing details:");
		
			for(Product p:cart)
			{
				System.out.println(p.name + " "+p.price);
				total +=p.price;
			}
			System.out.println("total bill:"  +total);
		}
		
	}
}


