public class Manager extends Employee {
    private String department;
    private final double bonus;

    public Manager(String name, int id, double baseSalary, String department, double bonus) {
        
        super(name, id, baseSalary); 
        this.department = department;
        this.bonus = bonus;
    }
    public double calculatePay() {
        return baseSalary + bonus; 
    }

    @Override
    public void displayID(){
        super.displayID();
        System.out.println("Department: " + department);
        System.out.println("Bonus: $" + bonus);
    }
}

class Developer extends Employee {
    private final double projectAllowance;

    public Developer(String name, int id, double baseSalary, double projectAllowance) {
        super(name, id, baseSalary);
        this.projectAllowance = projectAllowance;
    }


   
    
    @Override
    public void displayID(){
        super.displayID();
        System.out.println("Project Allowance: $" + projectAllowance);
    }
}