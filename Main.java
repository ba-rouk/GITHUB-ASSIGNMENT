public class Main {
    public static void main(String[] args) {

        System.out.println("\nQuestion 1 \n");
        BankAccount acc = new BankAccount("Miles","078856677",5000);
        acc.deposit(2000);
        acc.withdraw(1000);
        acc.printDetails();
        Rectangle rec = new Rectangle();
        Rectangle rec1 = new Rectangle(10);
        Rectangle rec2 = new Rectangle(5,10);
        System.out.println("The area of rectangle is : "+rec2.area());
        System.out.println("The perimeter of rectangle is : "+rec2.perimeter());
        rec2.scale(5);
        rec2.scale(2,7);

        System.out.println("\nQuestion 2 \n");
        Student st = new Student("Mpano",25 ,18 );
        
        System.out.println("Name : "+st.getName()+" Age : "+st.getAge()+" Grade : "+st.getGrade());
        st.setName("Bob");
        st.setAge(12);
        st.setGrade(15);
        System.out.println("Name : "+st.getName()+" Age : "+st.getAge()+" Grade : "+st.getGrade());

        System.out.println("\nQuestion 3 \n");
        Employee ep = new Employee("Marry", 120000);
        System.out.println("The employee monthly salary is : "+ ep.monthlyPay());
        ep.describe();
        Manager mg = new Manager("Thierry",ep.baseSalary, 10000);
        System.out.println("The manager monthly salary is : "+ mg.monthlyPay());
        mg.describe();

        Intern in = new Intern("Imisiolua ",ep.baseSalary );
        System.out.println("The intern monthly salary is : "+ in.monthlyPay());
        in.describe();

        System.out.println("\nQuestion 4 \n");
        Circle cr = new Circle(12);
        System.out.println("The area of circle is : "+cr.area());
        System.out.println("The shape is : "+cr.name());

        Square sr = new Square(12);
        System.out.println("The area of Square is : "+sr.area());
        System.out.println("The shape is : "+sr.name());

        Triangle tr = new Triangle(5,8);
        System.out.println("The area of Triangle is : "+tr.area());
        System.out.println("The shape is : "+tr.name());

        Shape sp = new Shape();
        Shape[] shapes = {
            new Circle(12),         
            new Square(12),         
            new Triangle(5, 8)   
        };
        Shape biggest = Shape.largest(shapes);

        if (biggest != null) {
            System.out.println("Largest shape: " + biggest.name());
            System.out.println("Largest area: " + biggest.area());
        }
    }

}
