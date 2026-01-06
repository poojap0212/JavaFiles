package ArrayList;

import java.util.ArrayList;
public class Attendance {
	
	public static void main(String args[]) {
		
		
		ArrayList<String>divisionA= new ArrayList<>();
		divisionA.add("riya");
		divisionA.add("priya");

		divisionA.add("yash");

		
		ArrayList<String>divisionB= new ArrayList<>();
		divisionB.add("aman");
		divisionB.add("tina");
		divisionB.add("yash");
		
		
		
		ArrayList<String>consoliatedList= new ArrayList<>(divisionA);
		
		for(String student: divisionB)
		if(!consoliatedList.contains(student)) {
			consoliatedList.add(student);
		}
		
		System.out.println("attendance of division A:"+divisionA);
		System.out.println("attendance of division B:"+divisionB);
		System.out.println("consoliated list:"+consoliatedList);
		
	}

}
