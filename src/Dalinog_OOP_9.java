import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeFormatter;

public class Dalinog_OOP_9 {
    public static void main(String[] args) {
        Employee e1 = new Employee("Alice", 55000.00, LocalDate.of(2018, 5, 10));
        Employee e2 = new Employee("Bob", 72000.00, LocalDate.of(2015, 11, 1));

        System.out.println(e1);
        System.out.println("Years of service: " + e1.yearsOfService());

        System.out.println();

        System.out.println(e2);
        System.out.println("Years of service: " + e2.yearsOfService());
    }
}

class Employee {
    private String name;
    private double salary;
    private LocalDate hireDate;
    private static final DateTimeFormatter DF = DateTimeFormatter.ISO_DATE;

    public Employee(String name, double salary, LocalDate hireDate) {
        this.name = name;
        this.salary = salary;
        this.hireDate = (hireDate == null) ? LocalDate.now() : hireDate;
    }

    public String getName() { return name; }
    public double getSalary() { return salary; }
    public LocalDate getHireDate() { return hireDate; }

    public void setName(String name) { this.name = name; }
    public void setSalary(double salary) { this.salary = salary; }
    public void setHireDate(LocalDate hireDate) { this.hireDate = hireDate; }

    // Returns full years between hire date and now
    public int yearsOfService() {
        if (hireDate == null) return 0;
        return Period.between(hireDate, LocalDate.now()).getYears();
    }

    @Override
    public String toString() {
        return String.format("%s - Salary: %.2f, Hire date: %s",
                name, salary, (hireDate == null ? "N/A" : hireDate.format(DF)));
    }
}
