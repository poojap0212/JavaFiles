package Vector;

import java.util.Vector;

public class MarathonDemo {
	
	public static void main(String args[]) {
		Vector<MarathonRunner> finishers=new Vector<>();
		
		finishers.add(new MarathonRunner("abc",1));
		finishers.add(new MarathonRunner("pqr",2));
		finishers.add(new MarathonRunner("xyz",3));
		
		if(!finishers.isEmpty()) {
			System.out.print("fist finisher:");
			finishers.firstElement().display();
			
			System.out.print("Last finisher");
			finishers.lastElement().display();
		}
	}

}
