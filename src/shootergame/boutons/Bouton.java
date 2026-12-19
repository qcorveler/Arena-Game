package shootergame.boutons;

import java.awt.Image;

import javax.swing.ImageIcon;

import shootergame.jeu.Coordinate;

public abstract class Bouton {

	// ATTRIBUTS //

	protected int x;
	protected int y;
	protected int largeur, hauteur;

	protected ImageIcon icoDesc;
	protected Image imgDesc;

	protected boolean DescVisible;
	protected boolean isVisible;

	// CONSTRUCTEUR //

	public Bouton(int x, int y, int largeur, int hauteur) {
		this.x = x; this.y = y;
		this.largeur = largeur; this.hauteur = hauteur;
	}

	// GETTERS //
	public int getX() {return x;}
	public int getY() {return y;}
	public int getXImg() {return this.getX();} // Identique à getX et getY sauf pour les boutons dont la range de clic est différente de l'image
	public int getYImg() {return this.getY();}

	public int getLargeur() {return largeur;}
	public int getHauteur() {return hauteur;}
	public Image getImgDesc() {return this.imgDesc;}
	public boolean DescIsVisible() {return this.DescVisible;}
	public boolean isVisible() {return this.isVisible;}

	// SETTERS //
	public void setX(int x) {this.x = x;}
	public void setY(int y) {this.y = y;}
	public void setLargeur(int largeur) {this.largeur = largeur;}
	public void setHauteur(int hauteur) {this.hauteur = hauteur;}
	public void setDescVisible(boolean b) {this.DescVisible = b;}
	public void setVisible(boolean b) {this.isVisible = b;}

	// MÉTHODES //
	public abstract void pressed();
	public abstract Image affiche();
	public abstract int getXdesc();
	public abstract int getYdesc();

	public boolean contient(Coordinate pointer) {
		if(pointer.getX() < this.getX() + this.getLargeur() && pointer.getX() > this.getX()
				&& pointer.getY() < this.getY() + this.getHauteur() && pointer.getY() > this.getY()) {
			return true;
		}
		return false;
	}
}
