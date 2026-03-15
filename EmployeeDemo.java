package Lab07;

class Employee {
    String name;
    double baseSalary;

    Employee(String name, double baseSalary) {
        this.name       = name;
        this.baseSalary = baseSalary;
    }
    public double calculateSalary() {
        return baseSalary;
    }
}
class Manager extends Employee {
    double bonus;

    Manager(String name, double baseSalary, double bonus) {
        super(name, baseSalary);
        this.bonus = bonus;
    }
    @Override
    public double calculateSalary() {
        return baseSalary + bonus;
    }
}
class Developer extends Employee {
    int overtimeHours;

    Developer(String name, double baseSalary, int overtimeHours) {
        super(name, baseSalary);
        this.overtimeHours = overtimeHours;
    }
    @Override
    public double calculateSalary() {
        return baseSalary + (overtimeHours * 500);
    }
}
class Intern extends Employee {
    Intern(String name, double baseSalary) {
        super(name, baseSalary);
    }
    @Override
    public double calculateSalary() {
        return baseSalary * 0.5;
    }
}
public class EmployeeDemo {
    public static void main(String[] args) {
        Employee[] staff = {
                new Manager("Uzair",   80000, 20000),
                new Developer("Moiz",   60000, 10),
                new Intern("Taha",  30000)
        };

        for (Employee e : staff) {
            System.out.printf("%-10s → Salary: $%.2f%n", e.name, e.calculateSalary());
        }
    }
}