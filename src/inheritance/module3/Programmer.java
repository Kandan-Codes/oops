package module3;

public class Programmer extends Employee {

    private String programmingLanguage;

    public Programmer(String employeeName, String jobTitle, String employeeAddress, double salary, String programmingLanguage) {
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
        return super.getSalary() * 0.12 + this.getSalary();
    }

    public String generatePerformanceReport() {
        return "Programmer " + super.getEmployeeName() + " is writing code well.";
    }

    public void managingProject() {
        System.out.println(this.getEmployeeName() + " is writing and maintaining code.");
    }

    public void employeeDetails() {
        super.employeeDetails();
        System.out.println("Using programming language: " + this.programmingLanguage);
        System.out.println("-------------------------------------------------------");
    }
}
