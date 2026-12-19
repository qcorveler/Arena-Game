package shootergame.balles;

import java.awt.Image;

import shootergame.bloc.Bloc;
import shootergame.personnages.Shooter;

public abstract class Balle {

	// ATTRIBUTS //

	protected int largeur, hauteur;
	protected int x, y;

	protected boolean marche;
	protected boolean versDroite;

	protected String nom;

	protected int dmg; // dégâts

	protected int xB, yB; // position de la balle dans l'image

	protected Shooter shooter;

	protected boolean explosive;
	protected boolean healing;
	public int heal;

	// CONSTRUCTEUR //

	public Balle(String nom, int x, int y, int largeur, int hauteur, int dmg, int xB, int yB, Shooter shooter) {
		this.x = x; this.y = y; this.largeur = largeur; this.hauteur = hauteur;
		this.marche = false;
		this.versDroite = true;

		this.nom = nom;
		this.dmg = dmg;
		this.xB = xB; this.yB = yB;

		this.shooter = shooter;

		this.explosive = false;
	}

	// GETTERS //

	public String getNom() {return nom;}

	public int getX() {return x;}
	public int getY() {return y;}

	public int getLargeur() {return largeur;}
	public int getHauteur() {return hauteur;}

	public int getDmg() {return dmg;}

	public boolean isVersDroite() {return versDroite;}

	public int getXB() {return this.xB;}
	public int getYB() {return this.yB;}

	public Shooter getShooter() {return this.shooter;}

	public boolean isExplosive() {return this.explosive;}
	public boolean isHealing() {return this.healing;}

	public int getHeal() {return this.heal;}

	// SETTERS //

	public void setNom(String nom) {this.nom = nom;}

	public void setX(int x) {this.x = x;}
	public void setY(int y) {this.y = y;}

	public void setLargeur(int largeur) {this.largeur = largeur;}
	public void setHauteur(int hauteur) {this.hauteur = hauteur;}

	public void setDmg(int dmg) {this.dmg = dmg;}
	public void setVersDroite(boolean b) {this.versDroite = b;}

	// MÉTHODES //

	public boolean proche(Bloc bloc) { //on teste si bloc est proche
		if(((this.x + this.xB > bloc.getX() - 10 && this.x + this.xB < bloc.getX() + bloc.getLargeur() + 10) || (this.x +this.xB + this.largeur > bloc.getX() - 10 && this.x + this.xB + this.largeur < bloc.getX() + bloc.getLargeur() + 10))
			&& ((this.y + this.yB < bloc.getY() + bloc.getHauteur() + 10 && this.y + this.yB > bloc.getY() - 10) || (this.y + this.yB + this.hauteur < bloc.getY() + bloc.getHauteur() + 10 && this.y + this.yB + this.hauteur > bloc.getY() - 10) )) {
			return true;
		}
		return false;
	}

	// contact à Droite de la balle
	public boolean contactDroite(Bloc bloc) {
		if (this.getX() + this.xB + this.getLargeur() < bloc.getX() || this.getX() + this.xB > bloc.getX() + 5 ||
			this.getY() + this.yB + this.getHauteur() <= bloc.getY()|| this.getY() + this.yB >= bloc.getY()+bloc.getHauteur()) {
			return false;
		}
		return true;
	}

		// contact à gauche de la balle
	public boolean contactGauche(Bloc bloc) {
		if (this.getX() + this.xB > bloc.getX() + bloc.getLargeur() || this.getX() + this.xB + this.getLargeur() < bloc.getX() + bloc.getLargeur()- 5 ||
			this.getY() + this.yB >= bloc.getY() + bloc.getHauteur()|| this.getY() + this.yB + this.getHauteur() <= bloc.getY()) {
			return false;
		}
		return true;
	}

		//contact au dessus de la balle
	public boolean contactDessus(Bloc bloc) {
		if (this.getY() + this.yB > bloc.getY() + bloc.getHauteur() + 5 || this.getY() + this.yB < bloc.getY() + bloc.getHauteur()
		 || this.getX() + this.xB + this.getLargeur() < bloc.getX() + 5 || this.getX() + this.xB > bloc.getX() + bloc.getLargeur() - 5) {
			return false;
		}
		return true;
	}

		//contact en dessous de la balle
	public boolean contactDessous(Bloc bloc) {
		if (this.getY() + this.yB + this.getHauteur() < bloc.getY() || this.getY() + this.yB + this.getHauteur() > bloc.getY() + 5
		 || this.getX() + this.xB + this.getLargeur() < bloc.getX() + 5 || this.getX() + this.xB> bloc.getX() + bloc.getLargeur() -5 ) {
			return false;
		}
		return true;
	}

	public boolean isInScene() {
		if (this.getX() + this.getXB()>38 && this.getX()+ this.getXB() + this.getLargeur() <921) {
			return true;
		}
		return false;
	}


	public abstract void contact(Bloc bloc);

	public abstract Image deplacementBullet();

	public abstract void explose();

}
