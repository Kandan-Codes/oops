package module3;

public abstract class Employee {

    private String employeeName;
    private String employeeAddress;
    private String jobTitle;
    private double salary;

    public Employee(String employeeName, String jobTitle, String employeeAddress, double salary) {
        this.employeeName = employeeName;
        this.jobTitle = jobTitle;
        this.employeeAddress = employeeAddress;
        this.salary = salary;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public void setEmployeeName(String employeeName) {
        this.employeeName = employeeName;
    }

    public String getEmployeeAddress() {
        return employeeAddress;
    }

    public void setEmployeeAddress(String employeeAddress) {
        this.employeeAddress = employeeAddress;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public double computeBonus() {
        return 0.05 * this.salary + this.salary;
    }

    public abstract String generatePerformanceReport();

    public abstract void managingProject();

    public void employeeDetails() {
        System.out.println("-------------------------------------------");
        System.out.println("Employee Name: " + this.employeeName);
        System.out.println("Employee Title: " + this.jobTitle);
        System.out.println("Employee Address: " + this.employeeAddress);
        System.out.println("Employee Salary: " + this.salary);
        System.out.println("Employee salary after bonus: " + this.computeBonus());
    }
}
