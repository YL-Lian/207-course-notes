/** A rectangle with a width and a height. */
public class Rectangle {
  private double width;
  private double height;

  /**
   * Creates a rectangle with the given width and height.
   *
   * @param width the width of this rectangle
   * @param height the height of this rectangle
   */
  public Rectangle(double width, double height) {
    this.width = width;
    this.height = height;
  }

  /**
   * The area of this rectangle.
   *
   * @return the width times the height
   */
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

  /**
   * Whether this rectangle has a larger area than {@code other}.
   *
   * @param other the rectangle to compare with
   * @return true if this area is greater than other's area
   */
  public boolean isLargerThan(Rectangle other) {
    return area() > other.area();
  }
}
