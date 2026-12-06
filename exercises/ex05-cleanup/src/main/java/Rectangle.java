public class Rectangle {
    private double width;
    private double height;

    public Rectangle(double width, double height) {
        this.width = width;
        this.height = height;
    }

    public double area() {
        return width * height;
    }

    /**
     * Multiplies both the width and the height by {@code factor}.
     *
     * @param factor the amount to scale each width and height by.
     */
    public void scale(double factor) {
        width *= factor;
        height *= factor;
    }

    public boolean isLargerThan(Rectangle other) {
        return area() > other.area();
    }
}
