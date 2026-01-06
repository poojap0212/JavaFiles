package InterfaceAbstractpkg;

public class Circle implements Area {
	public int r;
	double area;
	
	Circle(int r){
		this.r=r;
	}
	public void compute() {
		area=pi*r*r;
	}
	
	public void print()
	{
		System.out.println("area of circle:"+area);
	}

	

}
