package ExceptionHandling;

public class ExceptionDemo {
	
	public static void main(String args[]) {
		BookARide ride= new BookARide();
		try {
			ride.bookseat(5);
			
		}
		catch(RideOverBooked e) {
			System.out.println("error:"+e);
		}
	}

}
