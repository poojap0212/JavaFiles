package pkgOrgStructure;
/*
 * this class includes contructor
 */
public class Employee {
	public int empId;
	public String empNm;
	public int empAge;
	public String empPanCrd;
	public String empDept;
	public int empAadharCrd;
	public int empSal;
	public int empContactNbr;
	public int empExp;
	
	public Employee(int empId, String empNm, int empAge, String empPanCrd,String empDept, int empAadharCrd, int empSal,int empContactNbr,int empExp) {
		setEmpId(empId);
		setEmpNm( empNm);
		setEmpAge(empAge);
		setEmpPanCrd( empPanCrd);
		setEmpDept(empDept);
		setEmpAadharCrd(empAadharCrd) ;
		setEmpSal( empSal);
		setEmpContactNbr( empContactNbr);
		setEmpExp(empExp);    
		
		
		
		
		
		
		}

	public int getEmpId() {
		return empId;
	}

	public void setEmpId(int empId) {
		this.empId = empId;
	}

	public String getEmpNm() {
		return empNm;
	}

	public void setEmpNm(String empNm) {
		this.empNm = empNm;
	}

	public int getEmpAge() {
		return empAge;
	}

	public void setEmpAge(int empAge) {
		this.empAge = empAge;
	}

	public String getEmpPanCrd() {
		return empPanCrd;
	}

	public void setEmpPanCrd(String empPanCrd) {
		this.empPanCrd = empPanCrd;
	}

	public String getEmpDept() {
		return empDept;
	}

	public void setEmpDept(String empDept) {
		this.empDept = empDept;
	}

	public int getEmpAadharCrd() {
		return empAadharCrd;
	}

	public void setEmpAadharCrd(int empAadharCrd) {
		this.empAadharCrd = empAadharCrd;
	}

	public int getEmpSal() {
		return empSal;
	}

	public void setEmpSal(int empSal) {
		this.empSal = empSal;
	}

	public int getEmpContactNbr() {
		return empContactNbr;
	}

	public void setEmpContactNbr(int empContactNbr) {
		this.empContactNbr = empContactNbr;
	}

	public int getEmpExp() {
		return empExp;
	}

	public void setEmpExp(int empExp) {
		this.empExp = empExp;
	}
	
	public void details()
	{
		
		System.out.println("employee details:");
		System.out.println("employee id:"+empId);
		System.out.println("employee name:"+empNm);
		System.out.println("employee pancardno:"+empPanCrd);
		System.out.println("employee Department:"+empDept);
		System.out.println("employee adharcard no:"+empAadharCrd);
		System.out.println("employee salary:"+empSal);
		System.out.println("employee contactno:"+empContactNbr);
		System.out.println("employee experience:"+empExp);
		
		

		
	}
	
	public void computeSalary() {
		
	}
	

}
