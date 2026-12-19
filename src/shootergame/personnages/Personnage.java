package shootergame.personnages;

import java.awt.Image;

import javax.swing.ImageIcon;

import shootergame.balles.Balle;
import shootergame.bloc.Bloc;

public class Personnage {

	// Attributs //

	protected int largeur, hauteur;
	protected int x, y;

	protected boolean marche;
	protected boolean versDroite;

	public int compteur;

	// Constructeur //

	public Personnage(int x, int y, int largeur, int hauteur) {
		this.x = x; this.y = y; this.largeur = largeur; this.hauteur = hauteur;
		this.compteur = 0;
		this.marche = false;
		this.versDroite = true;
	}

	// GETTERS //

	public int getLargeur() {return largeur;}
	public int getHauteur() {return hauteur;}

	public int getX() {return x;}
	public int getY() {return y;}

	public boolean isMarche() {return marche;}
	public boolean isVersDroite() {return versDroite;}

	public int getCompteur() {return compteur;}

	// SETTERS //

	public void setX(int x) {this.x = x;}
	public void setY(int y) {this.y = y;}

	public void setMarche(boolean marche) {this.marche = marche;}
	public void setVersDroite(boolean versDroite) {this.versDroite = versDroite;}

	public void setCompteur(int compteur) {this.compteur = compteur;}

	// MÉTHODES //

	public Image marche(String nom, int frequence) { //Animation de la marche

		String str;
		ImageIcon ico;
		Image img;

		if(!this.isMarche() || this.getX() <= 40 || this.getX() + this.getLargeur() >= 921) { // Si le personnage ne marche pas ou qu'il est en dehors des limites de la map

			if(this.isVersDroite()) {str = "/images/personnages/" + nom + "Droite.png";} //On affiche son sprite arrêté (gauche ou droite)
			else {str = "/images/personnages/" + nom + "Gauche.png";}

		}else { // le personnage est en marche

			this.compteur++; //on augmente son compteur

			if(this.compteur / frequence == 0) { //Si le compteur est en dessous de la fréquence

				if(this.isVersDroite()) {str = "/images/personnages/" + nom + "Droite.png";} //il reste avec son sprite arrêté
				else {str = "/images/personnages/" + nom + "Gauche.png";}

			}else { // si le compteur est au dessus de la fréquence

				if(this.isVersDroite()) {str = "/images/personnages/" + nom + "Droite2.png";} //on change de sprite
				else {str = "/images/personnages/" + nom + "Gauche2.png";}

			}

			if(this.compteur == 2 * frequence) {this.compteur = 0;} // quand on augmente encore le compteur, on recommence
		}

		// AFFICHAGE DE L'IMAGE RÉSULTANTE //

		ico = new ImageIcon(getClass().getResource(str));
		img=ico.getImage();
		return img;

	}


	// contact à droite du personnage
	public boolean contactDroite(Bloc bloc) {
		if (this.getX() + this.getLargeur() < bloc.getX() || this.getX() > bloc.getX() + 5 || this.getY() >= bloc.getY()+bloc.getHauteur() || this.getY() + this.getHauteur() <= bloc.getY()) {
			return false;
		}
		return true;
	}

	// contact à gauche du personnage
	public boolean contactGauche(Bloc bloc) {
		if (this.getX() > bloc.getX() + bloc.getLargeur() || this.getX() + this.getLargeur() < bloc.getX() + bloc.getLargeur()- 5 || this.getY() + this.getHauteur() <= bloc.getY() || this.getY() >= bloc.getY()+bloc.getHauteur()) {
			return false;
		}
		return true;
	}

	//contact au dessus du personnage
	public boolean contactDessus(Bloc bloc) {
		if (this.getY() > bloc.getY() + bloc.getHauteur() + 5 || this.getY() < bloc.getY() + bloc.getHauteur() || this.getX() + this.getLargeur() < bloc.getX() + 5 || this.getX() > bloc.getX() + bloc.getLargeur() - 5) {
			return false;
		}
		return true;
	}

	//contact en dessous du personnage
	public boolean contactDessous(Bloc bloc) {
		if (this.getY() + this.getHauteur() < bloc.getY() || this.getY() + this.getHauteur() > bloc.getY() + 5 || this.getX() + this.getLargeur() < bloc.getX() + 5 || this.getX() > bloc.getX() + bloc.getLargeur() -5 ) {
			return false;
		}
		return true;
	}

	public boolean isInScene() {
		if ((this.getX()>38 && this.getX() + this.getLargeur() <921)) {
			return true;
		}
		return false;
	}

	public int getDistance(Balle b) {
		double d;
		int X = this.x + this.largeur/2 - (b.getX()+b.getXB() + b.getLargeur()/2);
		int Y = this.y + this.hauteur/2 - (b.getY()+b.getYB() + b.getHauteur()/2);
		d = Math.sqrt(Math.pow(X, 2)+Math.pow(Y, 2));
		return (int)d;
	}
}
