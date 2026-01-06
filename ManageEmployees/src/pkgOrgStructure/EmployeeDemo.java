package pkgOrgStructure;

public class EmployeeDemo {
	
	public static void main(String args[]) {
		
//	Employee emp= new Employee(1,"abc",20,"jkgjh","MCA",9088,78000,5678,6);
//	emp.details();
	
	Manager mnj = new Manager(2,"pqr",22,"hkjh","MBA",9809,9899878,9090,8,2,3);
	
//	Tester tst = new Tester(3,"jhh",20,"hjhh","MBA",9809,9899878,9090,8,"oiui","hjhk","jkhk");
//	tst.details();
//	Developer dvp = new Developer(3,"jhh",20,"hjhh","MBA",9809,9899878,9090,8,"oiui","hjhk","jkhk");
//	dvp.details();
	mnj.details();
//	System.out.println("salary of manager");
	mnj.computeSalary();
//	mnj.details();
		
		
	}

}
