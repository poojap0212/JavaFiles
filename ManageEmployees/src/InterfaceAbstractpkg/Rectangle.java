package InterfaceAbstractpkg;

public class Rectangle implements Area {
	public int l;
	public int b;
	
	public int area;
	
	Rectangle(int l,int b){
		this.l = l;
		this.b = b;
	}
	
	public void 
	compute() {
		area=l*b;
	}
	
	public void print()
	{
		System.out.println("area of rectangle:"+area);
	}

}
