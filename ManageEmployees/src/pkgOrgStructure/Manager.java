package pkgOrgStructure;

public class Manager extends Employee{
	public int noOfTeams;
	public int noOfReportees;
	
	public Manager(int empId, String empNm, int empAge, String empPanCrd,String empDept, int empAadharCrd, int empSal,int empContactNbr,int empExp,int noOfTeams,int noOfReportees) {
		
		super ( empId,  empNm,  empAge, empPanCrd, empDept,  empAadharCrd, empSal, empContactNbr, empExp);
		setNoOfTeams( noOfTeams);
		setNoOfReportees( noOfReportees);
		
		}

	public int getNoOfTeams() {
		return noOfTeams;
	}

	public void setNoOfTeams(int noOfTeams) {
		this.noOfTeams = noOfTeams;
	}

	public int getNoOfReportees() {
		return noOfReportees;
	}

	public void setNoOfReportees(int noOfReportees) {
		this.noOfReportees = noOfReportees;
	}

	
public void computeSalary() {
	
	setEmpSal(getEmpSal()*8);
		
	}
}
