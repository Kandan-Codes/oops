package module3;

public class Manager extends Employee {

    private int managingPeoples;

    public Manager(String employeeName, String jobTitle, String employeeAddress, double salary, int managingPeoples) {
        super(employeeName, jobTitle, employeeAddress, salary);
        this.managingPeoples = managingPeoples;
    }

    public int getManagingPeoples() {
        return managingPeoples;
    }

    public void setManagingPeoples(int managingPeoples) {
        this.managingPeoples = managingPeoples;
    }

    public double computeBonus() {
        return this.getSalary() * 0.25 + this.getSalary();
    }

    public String generatePerformanceReport() {
        return "Performance report for manager " + super.getEmployeeName() + " is Excellent!";
    }

    public void managingProject() {
        System.out.println("Manager " + super.getEmployeeName() + " is managing projects.");
    }

    public void employeeDetails() {
        super.employeeDetails();
        System.out.println("Managing peoples count: " + this.managingPeoples);
        System.out.println("-----------------------------------------------");
    }
}
