package salaries;


public class EmployeeSalary {
    private double salary;

    public EmployeeSalary(double salary) {
        this.salary = salary;
    }
    
    public double getSalary() {
        return salary;
    }
    public void updateSalary(double amount) {
        salary = salary + amount;
        System.out.println("Updated salary is : " + salary);
    }
    public void displaySalary() {
        System.out.println("Employee Salary : " + salary);
    }
}

