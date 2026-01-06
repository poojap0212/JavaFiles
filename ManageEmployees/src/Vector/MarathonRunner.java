package Vector;

//import java.util.Vector;

public class MarathonRunner {
	String name;
	int badgeno;
	
	MarathonRunner(String name,int badgeno){
		
		this.name=name;
		this.badgeno=badgeno;
	}
	
	void display() {
		System.out.println("name:"+name+"bandgeno:"+badgeno);
	}

}
