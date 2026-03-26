package module3;

public class Developer extends Employee {

    private String programmingLanguage;

    public Developer(String employeeName, String jobTitle, String employeeAddress, double salary, String programmingLanguage) {
        super(employeeName, jobTitle, employeeAddress, salary);
        this.programmingLanguage = programmingLanguage;
    }

    public String getProgrammingLanguage() {
        return programmingLanguage;
    }

    public void setProgrammingLanguage(String programmingLanguage) {
        this.programmingLanguage = programmingLanguage;
    }

    public double computeBonus() {
        return this.getSalary() * 0.10 + this.getSalary();
    }

    public String generatePerformanceReport() {
        return "Developer " + super.getEmployeeName() + " is doing great.";
    }

    public void managingProject() {
        System.out.println(this.getEmployeeName() + " is debugging a project.");
    }

    public void employeeDetails() {
        super.employeeDetails();
        System.out.println("Using programming language: " + this.programmingLanguage);
        System.out.println("-------------------------------------------------------");
    }
}
