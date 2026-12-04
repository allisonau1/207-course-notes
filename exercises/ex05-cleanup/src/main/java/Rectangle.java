/**
 *  Use CheckStyle to correct the file format.
 */
public class Rectangle {
    private double width;
    private double height;

    /**
     * Construct a Rectangle object.
     *
     * @param w the width.
     * @param h the height.
     */
    public Rectangle(double w, double h) {
        this.width = w;
        this.height = h;
    }

    /**
     * Calculate the area of the rectangle.
     *
     * @return the area of the rectangle.
     */
    public double area() {
        return width * height;
    }

    /**
     *
     * scales the rectangle
     *
     * @param factor any double
     */
    public void scale(double factor) {
        width = width * factor;
        height = height * factor;
    }

    /**
     *
     * @param other any instance
     * @return boolean larger or not
     */
    public boolean isLargerThan(Rectangle other) {
        return area() > other.area();
    }
}