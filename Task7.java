class Employee {
    private int empID;
    private String name;
    private double basicSalary;
    private int daysWorked;

    public void setInfo(int empID, String name, double basicSalary, int daysWorked) {
        this.empID = empID;
        this.name = name;
        this.basicSalary = basicSalary;
        this.daysWorked = daysWorked;
    }
    public int getEmpID() {
        return empID;
    }
    public String getName() {
        return name;
    }
    public double getBasicSalary() {
        return basicSalary;
    }
    public int getDaysWorked() {
        return daysWorked;
    }

    public Employee() {

    }
    public Employee(int empID, String name, double basicSalary, int daysWorked) {
        this.empID = empID;
        this.name = name;
        this.basicSalary = basicSalary;
        this.daysWorked = daysWorked;
    }
    public Employee(Employee e) {
        this.empID = e.empID;
        this.name = e.name;
        this.basicSalary = e.basicSalary;
        this.daysWorked = e.daysWorked;
    }

    public void calculateSalary() {
        double calSalary = (basicSalary/30) * daysWorked;
        System.out.println("Employee ID: " + empID + "\n Employee Name: " + name + "\nBasic Salary: " + basicSalary + "\n Working Days: " + daysWorked + "\n Your Salary: " + calSalary);
    }
    public void close() {
        System.out.println("Removing: " + empID + name + basicSalary + daysWorked);
    }
}

public class Task7 {
    public static void main(String[] args) {
        Employee e1 = new Employee();
        Employee e2 = new Employee(123,"Anas",15500,27);
        Employee e3 = new Employee(e2);

        e1.calculateSalary();
        e2.calculateSalary();
        e3.calculateSalary();

        e1.close();
        e2.close();
        e3.close();
    }
}