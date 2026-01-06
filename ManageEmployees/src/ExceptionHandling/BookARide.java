package ExceptionHandling;

public class BookARide {
	public void bookseat() {}
		
		private static final int max_seats=4;
		public void bookseat(int seats) throws RideOverBooked{
			if(seats>max_seats) {
				throw new RideOverBooked("booking failed");
			}
				else
				{
					System.out.println("booking successful");
				}
			
		
	
}


}
