public class Rectangle {
    /*
    A constructor is a special block of code inside a class that automatically runs to initialize a newly created object.

    Two Key Differences from an Ordinary Method

    1. Name and Return Type: A constructor must have the exact same name 
    as the class and has no return type (not even void), whereas an ordinary 
    method can have any name and must declare a return type (like void, int, or String).

    2. How It Is Called: A constructor is called automatically by the new keyword 
    when an object is created, whereas an ordinary method must be called manually 
    using the object's name (e.g., myCar.drive()).
    */
    double width;
    double height;

    Rectangle() {
        this(1.0, 1.0);
    }

    Rectangle(double side) {
        this(side, side);
    }

    Rectangle(double width, double height) {
        this.width = width;
        this.height = height;
    }


    double area() {
        return width * height;
    }

    double perimeter() {
        return 2 * (width + height);
    }


    void scale(double factor){
        this.width *= factor;
        this.height *= factor;
        System.out.println("width factors :"+ width);
        System.out.println("height factors :"+ height);
    }
    void scale(double fx, double fy){
        this.width *= fx;
        this.height *= fy;
        System.out.println("fx : "+width);
        System.out.println("fy : "+height);
    }


}
