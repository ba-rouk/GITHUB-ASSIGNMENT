public class Intern extends Employee{
    Intern (String name, double baseSalary){
        super(name,baseSalary);
    }
    @Override 
    // tells the Java compiler that a child class method is intentionally replacing 
    // a method with the same signature from its parent class.
    double monthlyPay(){
        return baseSalary / 2;
    }
    @Override
    void describe(){
        System.out.println("Name : " + name + " Pay : " + monthlyPay());
    } 

}
