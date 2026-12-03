public class Manager extends Employee {
    double bonus;
    
    Manager(String name, double baseSalary, double bonus) {
        super(name, baseSalary); 
        this.bonus = bonus;
    }
    @Override
    double monthlyPay() {
        return this.baseSalary + bonus;
    }
    @Override 
    void describe(){
        System.out.println("Name : " + name + " Pay : " + monthlyPay());
    } 
}
