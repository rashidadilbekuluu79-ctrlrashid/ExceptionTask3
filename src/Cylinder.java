public class Cylinder {
    private double length;
    private double width;
    private double height;
    private double radius;

    public Cylinder() {
    }

    public Cylinder(double length, double width, double height, double radius) {
        this.length = length;
        this.width = width;
        this.height = height;
        this.radius = radius;
    }

    public Cylinder(double radius, double height) {
        this.radius = radius;
        this.height = height;
    }

    public double getLength() {
        return length;
    }

    public void setLength(double length) {
        this.length = length;
    }

    public double getWidth() {
        return width;
    }

    public void setWidth(double width) {
        this.width = width;
    }

    public double getHeight() {
        return height;
    }

    public void setHeight(double height) {
        this.height = height;
    }

    public double getRadius() {
        return radius;
    }

    public void setRadius(double radius) {
        this.radius = radius;
    }

    public double areaCylinder(double radius, double height) {
        return 2 * Math.PI * radius * (height + radius);
    }

    public double volumeCylinder(double radius, double height) {
        return Math.PI * radius * radius * height;
    }

    @Override
    public String toString() {
        return " Figure " +
                "\nlength= " + length +
                "\nwidth= " + width +
                "\nheight= " + height +
                "\nradius =" + radius +
                '\n';
    }
}
