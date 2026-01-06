package ExceptionHandling;

public class BatteryDemo {
	public static void main(String args[]) {
		Battery bt= new Battery();
		
		try {
			bt.battery(6);
		}
		catch(LowBatteryException e){
			System.out.println("error"+ e);
		}
		try
		{
			bt.battery();
			
		}
		catch(InsufficientChargeException e){
			System.out.println("error"+ e);
		}

}
