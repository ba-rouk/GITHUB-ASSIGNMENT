public class Employee {
    /*
    
    Static Field vs. Instance Field

    • Static Field: Belongs to the class; only one copy exists and is shared by all objects.
    • Instance Field: Belongs to each object; every object gets its own separate copy.
    

    The super Keyword

    1. In a Constructor (super(...)): Calls the parent class constructor to initialize inherited fields (must be the first line).
	• Example: super(name); inside a Student constructor calls Person(name).
    2. In a Method (super.methodName()): Calls the parent class's version of an overridden method so the child class can reuse or add to it.
	• Example: super.makeSound(); inside Dog's makeSound() runs Animal's makeSound() first.
    */

    protected String name;
    protected double baseSalary;
    Employee(String name, double baseSalary){
        this.name = name;
        this.baseSalary = baseSalary;
    }
    double monthlyPay(){
        return baseSalary;
    }
    void describe(){
        System.out.println("Name : " + name + " Pay : " + baseSalary);
    } 
    
}
