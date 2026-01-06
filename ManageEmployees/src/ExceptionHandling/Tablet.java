package ExceptionHandling;

public class Tablet {
	
	public void weightoftablet() {
		
	}
	private static final int max_weight=500;
		
	public void weightoftablet(int weight) throws TabletWeightExceededException{
		if(weight>max_weight) {
			throw new TabletWeightExceededException("limit exceeded");
		}
		else
			{
				System.out.println("not exceeded");
			}
		}
	}


