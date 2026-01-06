package ExceptionHandling;

public class TabletDemo {

	public static void main(String args[]) {
		Tablet tb=new Tablet();
		try {
			tb.weightoftablet(300);
		}
		catch(TabletWeightExceededException e) {
			System.out.println("error:"+e);
		}
	}
}
