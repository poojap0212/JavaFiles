package Vector;
import java.util.Vector;
import java.util.Collections;
public class ScoreDemo {
	public static void main(String args[]) {
	Vector<Integer>scores =new Vector<>();
	
	scores.add(10);
	scores.add(20);
	scores.add(30);
	
	int first=Collections.max(scores);
	scores.remove(first);
	
	int second=Collections.max(scores);
	scores.remove(second);
	
	int third =Collections.max(scores);
	
	System.out.println("top 3 scorers:");
	System.out.println("1st:" +first);
	System.out.println("2nd:" +second);
	
	System.out.println("3rd:" +third);
	}
}
	
	
	
	
	
	
	
	


