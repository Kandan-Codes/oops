package module3;

public class Main {

    public static void main(String[] args) {

        Employee manager = new Manager("Sudhakar san", "Manager", "Chennai", 150000, 5);
        Employee developer = new Developer("Manikandan", "Java Developer", "Tenkasi", 55000, "java");
        Employee programmer = new Programmer("Siva suriya", "Database Designer", "Rajapalayam", 45000, "c++");

        Employee[] groupOfEmployees = {manager, developer, programmer};

        for(Employee employee : groupOfEmployees) {
            employee.generatePerformanceReport();
            employee.managingProject();
            employee.employeeDetails();
        }

    }

}
