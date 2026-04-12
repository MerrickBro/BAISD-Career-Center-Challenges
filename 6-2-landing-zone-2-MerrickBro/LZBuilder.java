@SuppressWarnings("unused")

// Define your class
public class LZBuilder {
    // Create your fields
    double radius;
    final double pi = 3.14159;
    double area;
    double diameter;
    double circumference;
    
    // No-arg constructor that sets radius to 0.0 --- I'm having trouble understanding what the point of this is.
    // -= ? =-
    
    // Constructor that accepts a radius 
    public LZBuilder(double r) {
        this.radius = r;
    }

    // Method to set the radius
    public void setRadius() { /* -= ? =- */ }

    // Method to retrieve the radius
    public void getRadius() { /* -= ? =- */ }

    // Method to retrieve the area
    public double getArea() {
        return this.area = pi * radius * radius;
    }

    // Method to retrieve the diameter
    public double getDiameter() {
        return this.diameter = radius * 2;
    }

    // Method to retrieve the circumference
    public double getCircumference() {
        return this.circumference = 2 * pi * radius;
    }
}