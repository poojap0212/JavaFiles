package InterfaceAbstractpkg;

public class InterfaceDemo {
	
	public static void main(String args[]) {
		
		Rectangle rec = new Rectangle(2,3);
		Circle cir= new Circle(2);
		rec.compute();
		rec.print();
		cir.compute();
		cir.print();		
	}

}
