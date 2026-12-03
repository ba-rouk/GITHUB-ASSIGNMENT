public class Shape {
    /*
        Method overloading is having multiple methods in the same class
        with the same name but different parameters, while method overriding 
        is redefining an inherited parent method in a child class with the exact same signature.
        
        • Compile Time: Method overloading is resolved at compile time.
        • Runtime: Method overriding is resolved at runtime.
    */
    double area(){
        return 0;
    }
    String name(){
        return "Shape";
    }
    public static Shape largest(Shape[] shapes) {
        Shape max = null;
        double maxArea = 0; 

        for (int i = 0; i < shapes.length; i++) {
            if (shapes[i].area() > maxArea) {
                maxArea = shapes[i].area(); 
                max = shapes[i];            
            }
        }

        return max;
    }

}
