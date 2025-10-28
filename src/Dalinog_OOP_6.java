public class Dalinog_OOP_6 {
    public static void main(String[] args) {
        Employee emp1 = new Employee("Alice", "Developer", 60000);
        Employee emp2 = new Employee("Bob", "Manager", 80000);

        System.out.println(emp1);
        System.out.println(emp2);

        emp1.raiseByPercent(10);   
        emp2.giveBonus(5000);     

        System.out.printf("%s's annual salary: %.2f%n", emp1.getName(), emp1.getAnnualSalary());
        System.out.printf("%s's annual salary: %.2f%n", emp2.getName(), emp2.getAnnualSalary());

        emp1.setJobTitle("Senior Developer");
        emp2.setSalary(85000);

        System.out.println("After further updates:");
        System.out.println(emp1);
        System.out.println(emp2);
    }
}

class Employee {
    private String name;
    private String jobTitle;
    private double salary; 

    public Employee(String name, String jobTitle, double salary) {
        this.name = name;
        this.jobTitle = jobTitle;
        this.salary = salary;
    }

    
    public String getName() { return name; }
    public String getJobTitle() { return jobTitle; }
    public double getAnnualSalary() { return salary; }
    public double getMonthlySalary() { return salary / 12.0; }

    
    public void setName(String name) { this.name = name; }
    public void setJobTitle(String jobTitle) { this.jobTitle = jobTitle; }
    public void setSalary(double salary) { this.salary = salary; }

  
    public void raiseByPercent(double percent) {
        salary += salary * (percent / 100.0);
    }

    public void giveBonus(double amount) {
        if (amount > 0) salary += amount;
    }

    @Override
    public String toString() {
        return String.format("%s - %s: annual=%.2f (monthly=%.2f)", name, jobTitle, salary, getMonthlySalary());
    }
}
