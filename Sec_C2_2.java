
class Employee {

    int employeeId;
    String employeeName;
    double basicSalary;

    Employee(int employeeId, String employeeName, double basicSalary) {
        this.employeeId = employeeId;
        this.employeeName = employeeName;
        this.basicSalary = basicSalary;
    }

    double calculateSalary() {
        return basicSalary;
    }
}

class Developer extends Employee {

    Developer(int employeeId, String employeeName, double basicSalary) {
        super(employeeId, employeeName, basicSalary);
    }

    // Method Overriding
    @Override
    double calculateSalary() {
        return basicSalary + (basicSalary * 0.10);
    }
}

public class Sec_C2_2 {
    public static void main(String[] args) {

        Developer d1 = new Developer(101, "Rahul", 50000);

        System.out.println("Employee ID: " + d1.employeeId);
        System.out.println("Employee Name: " + d1.employeeName);
        System.out.println("Final Salary: " + d1.calculateSalary());
    }
}
