package pkgOrgStructure;

public class Developer extends Employee{
	public String nameOfTheTeams;
	public String nameOfTheManager;
	public String technologies;
	

	public Developer(int empId, String empNm, int empAge, String empPanCrd,String empDept, int empAadharCrd, int empSal,int empContactNbr,int empExp,String nameOfTheTeams,String nameOfTheManager,String technologies) {
		super ( empId,  empNm,  empAge, empPanCrd, empDept,  empAadharCrd, empSal, empContactNbr, empExp);
		setNameOfTheTeams(nameOfTheTeams);
		setNameOfTheManager(nameOfTheManager);
		setTechnologies( technologies);
		
		
		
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


	public String getTechnologies() {
		return technologies;
	}


	public void setTechnologies(String technologies) {
		this.technologies = technologies;
	}
	
	public void details() {
		super.details();
		System.out.println("name of the manager :"+nameOfTheManager);
		System.out.println("technologies :"+technologies);
	}
	
	public void computeSalary() {
		
		setEmpSal(getEmpSal()*6);
			
		}
}
