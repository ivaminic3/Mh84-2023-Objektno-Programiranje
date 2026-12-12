package geometry;

import java.awt.Graphics;

public class Line extends Shape {
	private Point startPoint;
	private Point endPoint;
	private boolean selected;

	public Line() {

	}

	public Line(Point startPoint, Point endPoint) {
		this.startPoint = startPoint;
		this.endPoint = endPoint;

	}

	public Line(Point startPoint, Point endPoint, boolean selected) {
		this(startPoint, endPoint);
		this.selected = selected;

	}

	public double length() {
		return startPoint.distance(endPoint);// sve sto je tipa point moze da koristi sve metode te kalase a i distance
												// is set as public
	}

	@Override
	public String toString() {
		return String.format("(%s,%s) -> (%s,%s)", startPoint.getX(), startPoint.getY(), endPoint.getX(),
				endPoint.getY());
	}

	public Point getStartPoint() {
		return startPoint;

	}

	public void setStartPoint(Point startPoint) {

		this.startPoint = startPoint;
	}

	public Point getEndPoint() {
		return endPoint;
	}

	public void setEndPoint(Point endPoint) {
		this.endPoint = endPoint;
	}

	public boolean isSelected() {
		return selected;
	}

	public void setSelected(boolean selected) {
		this.selected = selected;
	}

	
	@Override
	public void draw(Graphics g) {
		g.drawLine(startPoint.getX(), startPoint.getY(), endPoint.getX(), endPoint.getY());
		
	}
	@Override
	public void moveTo(int x, int y) {
		// metoda bez implmentacije

	}

	@Override
	public void moveBy(int byX, int byY) {
		// TODO Auto-generated method stub
		startPoint.moveBy(byX, byY);
		endPoint.moveBy(byX, byY);

	}

	@Override
	public int compareTo(Shape o) {
		if (o instanceof Line) {
			Line temp = (Line) o;
			return (int) (length() - temp.length());
		}
		return 0;
	}

	@Override
	public boolean contains(int x, int y) {
		Point click = new Point(x, y);
		return (length() - (startPoint.distance(click) + endPoint.distance(click))) <= 2;

	}

	@Override
	public void draw(Graphics g) {
		// TODO Auto-generated method stub

	}

}
