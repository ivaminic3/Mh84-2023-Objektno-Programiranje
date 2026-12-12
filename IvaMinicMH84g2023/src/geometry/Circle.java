package geometry;

import java.awt.Graphics;

public class Circle extends Shape {

	protected int radius;
	protected Point center;
	private boolean selected;

	public Circle() {

	}

	public Circle(int radius, Point center) {
		this.radius = radius;
		this.center = center;
	}

	public Circle(int radius, Point center, boolean selected) {
		this(radius, center);
		this.selected = selected;

	}

	public double circumference() {
		return 2 * radius * Math.PI;

	}

	@Override
	public void draw(Graphics g) {
		g.drawOval(center.getX() - radius, center.getY() - radius, radius * 2, radius * 2);
	}

	@Override

	public boolean contains(int x, int y) {
		double distance = Math.sqrt(

				Math.pow(x - center.getX(), 2) + Math.pow(y - center.getY(), 2));
		return distance <= radius + 2;
	}

	public boolean contains(Point click) {
		return contains(click.getX(), click.getY());
	}

	@Override
	public String toString() {
		return String.format("(%s,%s) -> (%s)", center.getX(), center.getY(), radius);
	}

	public double area() {
		System.out.println("Pozvana je area iz Circle-a");
		return Math.PI * radius * radius;
	}

	public int getRadius() {
		return radius;
	}

	public void setRadius(int radius) {
		this.radius = radius;
	}

	public Point getCenter() {
		return center;
	}

	public void setCenter(Point center) {
		this.center = center;
	}

	@Override
	public void moveTo(int x, int y) {
		center.moveTo(x, y);

	}

	@Override
	public void moveBy(int byX, int byY) {
		center.moveBy(byX, byY);

	}

	@Override
	public int compareTo(Shape o) {
		if (o instanceof Circle) {
			Circle temp = (Circle) o;
			return (int) (area() - temp.area());
		}
		return 0;
	}

	@Override
	public void draw(Graphics g) {
		// TODO Auto-generated method stub

	}

}
