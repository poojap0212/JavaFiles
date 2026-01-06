package pkgOrgStructure;

public class Tester extends Employee {
	public String nameOfTheTeams;
	public String nameOfTheManager;
	public String testingType;
	public Tester(int empId, String empNm, int empAge, String empPanCrd,String empDept, int empAadharCrd, int empSal,int empContactNbr,int empExp,String nameOfTheTeams,String nameOfTheManager,
	 String testingType) {
		
		super ( empId,  empNm,  empAge, empPanCrd, empDept,  empAadharCrd, empSal, empContactNbr, empExp);
		setNameOfTheTeams(nameOfTheTeams);
		setNameOfTheManager( nameOfTheManager);
		 setTestingType( testingType);
		
		
		}
	public String getNameOfTheTeams() {
		return nameOfTheTeams;
	}
	public void setNameOfTheTeams(String nameOfTheTeams) {
		this.nameOfTheTeams = nameOfTheTeams;
	}
	public String getNameOfTheManager() {
		return nameOfTheManager;
	}
	public void setNameOfTheManager(String nameOfTheManager) {
		this.nameOfTheManager = nameOfTheManager;
	}
	public String getTestingType() {
		return testingType;
	}
	public void setTestingType(String testingType) {
		this.testingType = testingType;
	}
	
	public void details(){
		super.details();
		System.out.println("name of teams:"+nameOfTheTeams);
		System.out.println("name of manager :"+nameOfTheManager);
		System.out.println("testing type :"+testingType);
		
	}
	
	public void computeSalary() {
		
		setEmpSal(getEmpSal()*5);
			
		}
	
}
