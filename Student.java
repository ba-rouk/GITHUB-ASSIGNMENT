public class Student {
    /*
    Encapsulation is bundling data and methods together inside a class while hiding the internal data (private) and controlling access through public methods.

    Two Key Benefits

    1. Data Protection: Prevents invalid or unauthorized changes to fields through validation in setters.
    2. Easy Maintenance: Lets you update internal code without breaking the rest of the program.
    */
    private String name;
    private int age;
    private double grade;

    
    public Student(String name, int age, double grade) {
        setName(name);
        setAge(age);
        setGrade(grade);
    }
    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public double getGrade() {
        return grade;
    }

    public void setName(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name cannot be null or blank.");
        }
        this.name = name;
    }

    public void setAge(int age) {
        if (age < 5 || age > 100) {
            throw new IllegalArgumentException("Age must be between 5 and 100.");
        }
        this.age = age;
    }

    public void setGrade(double grade) {
        if (grade < 0 || grade > 20) {
            throw new IllegalArgumentException("Grade must be between 0 and 20.");
        }
        this.grade = grade;
    }


    public boolean isPassing() {
        return grade >= 10;
    }
}
