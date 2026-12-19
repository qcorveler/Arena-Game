package shootergame.bloc;

import java.util.Random;

import shootergame.jeu.Coordinate;

public class Bloc {

	// ATTRIBUTS //

	private int hauteur, largeur;
	private int x, y;

	private int stage;

	private boolean ceiling;

	// CONSTRUCTEUR //

	public Bloc(int x, int y, int hauteur, int largeur, int stage, boolean ceiling) {
		this.x = x;
		this.y = y;
		this.hauteur = hauteur;
		this.largeur = largeur;

		this.stage = stage;

		this.ceiling = ceiling;
	}

	// GETTERS //

	public int getHauteur() {return hauteur;}
	public int getLargeur() {return largeur;}
	public int getX() {return x;}
	public int getY() {return y;}
	public int getStage() {return this.stage;}

	public boolean isCeiling() {return this.ceiling;}
	// SETTERS //

	public void setHauteur(int hauteur) {this.hauteur = hauteur;}
	public void setLargeur(int largeur) {this.largeur = largeur;}
	public void setX(int x) {this.x = x;}
	public void setY(int y) {this.y = y;}

	// MÉTHODES //

	public boolean isInBloc(int x, int y) {
		if(x < this.x+this.largeur && x > this.x && y < this.y + this.hauteur && y > this.y)
		{return true;}
		else
		{return false;}
	}

	public int Getout(int Y) {
		if(Math.abs(this.y - Y) < Math.abs(this.y + this.hauteur - Y)) {return this.y-5;}
		else {return this.y+this.hauteur + 5;}
	}

	public Coordinate RandomPos() { // Renvoie une position aléatoire sur le bloc
		Coordinate pos = new Coordinate(0,0);
		Random r = new Random();
		pos.setX(r.nextInt(this.largeur - 50) + this.x +10); // On évite d'être trop proche des bords
		pos.setY(this.y);
		return pos;
	}

}
