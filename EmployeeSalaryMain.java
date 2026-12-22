import java.util.Scanner;

public class EmployeeSalaryMain {

    public static Employee getEmployeeDetails() {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter Id: ");
        int id = scanner.nextInt();
        scanner.nextLine(); // Consume the newline character

        System.out.print("Enter Name: ");
        String name = scanner.next();

        System.out.print("Enter Salary: ");
        double salary = scanner.nextDouble();

        Employee employee = new Employee();
        employee.setEmployeeId(id);
        employee.setEmployeeName(name);
        employee.setSalary(salary);
        return employee;
    }

    public static int getPFpercentage() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter PF percentage: ");
        return scanner.nextInt();
    }

    public static void main(String[] args) {
        Employee employee = getEmployeeDetails();
        int pf = getPFpercentage();

        employee.calculateSalary(pf);

        System.out.println("Id: " + employee.getEmployeeId());
        System.out.println("Name: " + employee.getEmployeeName());
        System.out.println("Salary: " + employee.getSalary());
        System.out.println("Net Salary: " + employee.getNetSalary());
    }
}

class Employee {
    private int id;
    private String name;
    private double salary;
    private double netSalary;

    public int getEmployeeId() {
        return id;
    }

    public void setEmployeeId(int id) {
        this.id = id;
    }

    public String getEmployeeName() {
        return name;
    }

    public void setEmployeeName(String name) {
        this.name = name;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public double getNetSalary() {
        return netSalary;
    }

    public void calculateSalary(int pfPercentage) {
        double pfAmount = (salary * pfPercentage) / 100;
        this.netSalary = salary - pfAmount;
    }
}