package geometry;

import java.awt.Graphics;

public class Point extends Shape {

	private int x;
	private int y;

	// private boolean selected;
	// polimorfizam isto ponosanja ne raylicite nacine
	// konstruktori su na vrhu klase, nemaju povratni tip podatka
	// implicitno podrayumjecvani konstruktor, ne mora eksplicitno da se navodi ako
	// postoje drugi konstruktori
	public Point() {

	}

	// mozemo da imamo dva ista konstruktora, tj. metoda, samo ako su ima parametri
	// razliciti
	// ova pojava se naziva--> Overloading
	public Point(int x, int y) {
		this.x = x;
		this.y = y;
	}

	public Point(int x, int y, boolean selected) {
		/*
		 * primjer nasledjivanja konstruktora this.x = x; this.y = y;
		 */

		this(x, y);
		this.selected = selected;
	}

	public double distance(Point p) {
		int dx = x - p.getX();
		int dy = y - p.getY();
		return Math.sqrt(dx * dx + dy * dy);
	}

	public void draw(Graphics g) {
		g.drawLine(x + 3, y, x - 3, y); // ---
		g.drawLine(x, y + 3, x, y - 3); // |

	}

	@Override
	public void moveTo(int x, int y) {
		this.x = x;
		this.y = y;
	}

	@Override
	public void moveBy(int byX, int byY) {
		x += byX;
		y += byY;
	}

	@Override
	public boolean contains(int x, int y) {

		return distance(new Point(x, y)) <= 2;

	}

	@Override
	public String toString() {// return String.format("(%s,%s) " , x,y);
		return "(" + x + "," + y + ")";
	}

	@Override
	public int compareTo(Shape o) {
		if (o instanceof Point) {
			Point temp = (Point) o;
			return (int) (distance(new Point(0, 0)) - temp.distance(new Point(0, 0)));
		}
		return 0;

	}

	@Override
	public boolean equals(Object o) {
		/* kad stavimo object moyemo da prosledimo bilo sta */
		if (o instanceof Point) {
			Point temp = (Point) o;
			/* kastovanje reference */
			if (this.x == temp.getX() && this.y == temp.getY())
				return true;

		}
		return false;

	}

	public int getX() {
		return x;
	}

	public int getY() {
		return y;
	}// vraca celobrojnu vrijednost

//		public boolean isSelected() {
//		return selected;
//		}//vraca true ili false

	public void setX(int x) {
		this.x = x; // diferenciramo atribut od parametra sa this.
		// referenca na objekat
	}

	public void setY(int y) {
		this.y = y;
	}

	@Override
	public void draw(Graphics g) {
		// TODO Auto-generated method stub

	}

	// zadatak 3 i zadaci za samostalni rad za domacii
}
