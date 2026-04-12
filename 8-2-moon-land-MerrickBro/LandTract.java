public class LandTract {
    // Variables
    double length;
    double width;
    double area;

    // Your toString method should return a formatted string as follows:
    @Override
    public String toString() {
        String string = ("Length = " + String.format("%.2f", this.length) + "\nWidth = " + String.format("%.2f", this.width) + "\nArea = " + String.format("%.2f", this.area));
        return string;
    }

    // Object Constructor
    public LandTract(double w, double l) {
        this.length = l;
        this.width = w;
        this.area = l*w;
    }

    // Equals check
    public boolean equals(LandTract other) {
        return this.area == other.area;
    }
}