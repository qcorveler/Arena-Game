package shootergame.items;

import java.awt.Image;

import javax.swing.ImageIcon;

import shootergame.jeu.Coordinate;
import shootergame.jeu.Main;
import shootergame.personnages.Shooter;

public abstract class Item {

	/*	AJOUTER DES ITEMS
	 *
	 *	récupérer les images de l'item en question
	 *	créer la classe de l'item
	 *	Ajouter l'item lors de la création de la map
	 *
	 *
	 * */

	// VARIABLES //

	protected String nom;
	protected int x, y;
	protected int xi, yi;

	protected int largeur, hauteur;

	protected int compteur;

	protected boolean hidden;

	protected boolean gray;

	// CONSTRUCTEUR //

	public Item(String nom, int x, int y) {
		this.x = x; this.y = y;
		this.nom = nom;
		this.compteur = 0;
		this.hidden = true;
		this.xi = 0; this.yi = 0;
	}

	// GETTERS //

	public int getX() {return this.x;}
	public int getY() {return this.y;}

	public int getXi() {return this.xi;}
	public int getYi() {return this.yi;}

	public String getNom() {return this.nom;}
	public int getLargeur() {return this.largeur;}
	public int getHauteur() {return this.hauteur;}

	public boolean isHidden() {return this.hidden;}
	public boolean isGray() {return this.gray;}

	// SETTERS //

	public void setX(int j) {this.x = j;}
	public void setY(int j) {this.y = j;}
	public void setPos(Coordinate c) {this.x = c.getX(); this.y = c.getY();}
	public void setPos(int x, int y) {this.x = x; this.y = y;}

	// MÉTHODES //

	public boolean Itemthere(Coordinate c) {
		for (Item i : Main.map.items) { // test pour tous les items présents si un item est présent sur la range de coordonée
			if (c.getY() == i.getY()+ i.getHauteur() + i.getYi()) {
				if(c.getX() > i.getX()+i.getXi()-50		&&		c.getX() < i.getX()+i.getXi()+i.getLargeur() + 10 ) {
					return true;
				}
			}

		}
		return false;
	}

	public Image affiche() {

		ImageIcon ico;
		Image img;
		int nb;
		this.compteur ++;
		nb = this.compteur/10 +1;
		if(this.compteur >= 40) {this.compteur = -10; nb = 1;}
//		if (this.compteur < 20) {nb = 1;}//		else if (this.compteur < 40) {nb = 2;}//		else if (this.compteur < 60) {nb = 3;}//		else if (this.compteur < 80) {nb = 4;}//		else {this.compteur = 0; nb = 1;}
		ico = new ImageIcon(getClass().getResource("/images/items/"+this.nom+"_"+nb+".png"));
		img = ico.getImage();
		return img;
	}

	public abstract void looted(Shooter S);
}
