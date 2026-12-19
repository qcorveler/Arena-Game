package shootergame.jeu;

import java.awt.Point;

public class Coordinate {

	// ATTRIBUTS //
	private int x, y;

	// CONSTRUCTEURS //

	public Coordinate(int x, int y) {
		this.x = x;
		this.y = y;
	}

	public Coordinate(Point p) {
		this.x = (int) p.getX();
		this.y = (int) p.getY();
	}


	// GETTERS //
	public int getX() {return this.x;}
	public int getY() {return this.y;}

	// SETTERS //

	public void setX(int x) {this.x = x;}
	public void setY(int y) {this.y = y;}
}
