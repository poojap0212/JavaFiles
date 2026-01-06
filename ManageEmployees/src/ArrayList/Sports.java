package ArrayList;

import java.util.ArrayList;
public class Sports {
	
	public static void main(String args[]) {
		ArrayList<String>football= new ArrayList<>();
		
		football.add("abc");
		football.add("xyz");
		football.add("pqr");
		football.add("mno");
		
		ArrayList<String>Cricket= new ArrayList();
		Cricket.add("mno");
		Cricket.add("ijk");
		Cricket.add("efg");
		
		
		ArrayList<String>coreTeam= new ArrayList<>();
		
		for(String player: football) {
			if(Cricket.contains(player)) {
				coreTeam.add(player);
			}
		}
		System.out.println("Sports Core Team:" +coreTeam);
		
	}

}
