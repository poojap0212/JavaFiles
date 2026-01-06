package ExceptionHandling;

public class Battery {
	public void battery() {}
	private static final int max_battery=20;
	private static final int power_battery=10;
	
	public void battery(int batterylevel) throws LowBatteryException,InsufficientChargeException{
		if (batterylevel>max_battery) {
			throw new LowBatteryException("start charging the device");
		}
		else {
			System.out.println("charging is sufficient");
		}
	}
	

}
