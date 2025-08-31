class Employee {
    private String empId;
    private String empName;
    private String department;
    private double baseSalary;
    private String empType;
    private static int totalEmployees = 0;

    public Employee(String empName, String department, double baseSalary, double bonus) {
        this.empId = generateEmpId();
        this.empName = empName;
        this.department = department;
        this.baseSalary = baseSalary + bonus;
        this.empType = "Full-Time";
        totalEmployees++;
    }

    public Employee(String empName, String department, double hourlyRate, int hoursWorked) {
        this.empId = generateEmpId();
        this.empName = empName;
        this.department = department;
        this.baseSalary = hourlyRate * hoursWorked;
        this.empType = "Part-Time";
        totalEmployees++;
    }

    public Employee(String empName, String department, double contractAmount) {
        this.empId = generateEmpId();
        this.empName = empName;
        this.department = department;
        this.baseSalary = contractAmount;
        this.empType = "Contract";
        totalEmployees++;
    }

    public double calculateSalary(double bonus) {
        return baseSalary + bonus;
    }

    public double calculateSalary(int hoursWorked, double hourlyRate) {
        return hourlyRate * hoursWorked;
    }

    public double calculateSalary() {
        return baseSalary;
    }

    public double calculateTax(double rate) {
        return baseSalary * rate / 100.0;
    }

    public double calculateTax() {
        switch (empType) {
            case "Full-Time":
                return baseSalary * 0.20;
            case "Part-Time":
                return baseSalary * 0.10;
            case "Contract":
                return baseSalary * 0.15;
            default:
                return 0.0;
        }
    }

    public void generatePaySlip() {
        double salary = calculateSalary();
        double tax = calculateTax();
        System.out.println("---- Pay Slip ----");
        System.out.println("Employee ID: " + empId);
        System.out.println("Name: " + empName);
        System.out.println("Department: " + department);
        System.out.println("Type: " + empType);
        System.out.println("Salary: " + salary);
        System.out.println("Tax Deducted: " + tax);
        System.out.println("Net Salary: " + (salary - tax));
        System.out.println("------------------");
    }

    public void displayEmployeeInfo() {
        System.out.println("Employee ID: " + empId);
        System.out.println("Name: " + empName);
        System.out.println("Department: " + department);
        System.out.println("Type: " + empType);
        System.out.println("------------------");
    }

    public static int getTotalEmployees() {
        return totalEmployees;
    }

    private static String generateEmpId() {
        return String.format("E%03d", totalEmployees + 1);
    }
}

public class Main {
    public static void main(String[] args) {
        Employee e1 = new Employee("Alice", "IT", 50000, 5000);
        Employee e2 = new Employee("Bob", "HR", 200, 80);
        Employee e3 = new Employee("Charlie", "Finance", 40000);

        e1.generatePaySlip();
        e2.generatePaySlip();
        e3.generatePaySlip();

        e1.displayEmployeeInfo();
        e2.displayEmployeeInfo();
        e3.displayEmployeeInfo();

        System.out.println("Total Employees: " + Employee.getTotalEmployees());

        double bonusSalary = e1.calculateSalary(2000);
        System.out.println("Alice Salary with Extra Bonus: " + bonusSalary);

        double hourlySalary = e2.calculateSalary(100, 250);
        System.out.println("Bob Salary with Different Hours: " + hourlySalary);
    }
}
