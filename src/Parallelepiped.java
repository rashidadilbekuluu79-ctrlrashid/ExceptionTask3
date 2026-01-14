public class Parallelepiped {
    private double length;
    private double width;
    private double height;
    private double radius;

    public Parallelepiped() {
    }

    public Parallelepiped(double length, double width, double height, double radius) {
        this.length = length;
        this.width = width;
        this.height = height;
        this.radius = radius;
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

    public double areaParallelepiped(double height, double length, double width) {
        return 2 * ((height * length) + (length * width) + (height * width));
    }

    public double volumeParallelepiped(double height, double length, double width) {
        return (length * width * height);
    }

    @Override
    public String toString() {
        return " Parallelepiped " +
                "\nlength=" + length +
                "\nwidth=" + width +
                "\nheight=" + height +
                "\nradius=" + radius +
                '\n';
    }
}
