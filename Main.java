import employees.Employee;
import salaries.EmployeeSalary;

public class Main {
    public static void main(String[] args) {
        // Student s1 = new Student(1,"P99",5);
        // s1.displayDetails();
        
        // User user1 = new User("Deepu");
        // user1.displayUser();
        // UserAccount acc1 = new UserAccount(1234567890, 15000);
        // acc1.displayAccountDetails();
        // acc1.Deposit(5000);
        // acc1.displayAccountDetails();

        // Car car1 = new Car("BMW", "X5", 120);
        // car1.displayCarDetails();
        // car1.accelerate(30);
        // car1.displayCarDetails();
        // car1.brake(151);
        // car1.displayCarDetails();

        Employee emp1 = new Employee(1, "Deepu", "AI Solutions");
        emp1.displayEmpDetails();
        EmployeeSalary empSal1 = new EmployeeSalary(50000);
        empSal1.displaySalary();
        empSal1.updateSalary(5000);
        emp1.displayEmpDetails();
        empSal1.displaySalary();
    }    
}
