package shootergame.particules;

import java.awt.Image;

import javax.swing.ImageIcon;

import shootergame.jeu.Main;

public class Particule {

	// ATTRIBUTS //

	protected String nom;

	protected int x, y;

	protected Image imgParticle;
	protected ImageIcon icoParticle;

	protected int compteur;				// compteur permettant de suivre l'évolution de la particule à l'écran

	protected int tpsaffiche;				// tps maximal où la particule sera affichée

	protected int type; 					// Type de la particule --->  	Type 1 : Particule immobile qui disparaît au bout de tpsaffiche
										//								Type 2 : Particule mobile qui change d'image
	protected int nbp;
	protected int nbpmax;

	// CONSTRUCTEURS //

	// Constructeur 1 --- Particule fixe //
	public Particule(String nom, int x, int y, int tps) {

		this.nom = nom;
		this.x = x; this.y = y;

		this.icoParticle = new ImageIcon(getClass().getResource("/images/particles/"+this.nom+".png"));
		this.imgParticle = this.icoParticle.getImage();

		this.compteur = 0;

		this.tpsaffiche =tps;

		this.type = 1;
		this.nbp = 1;
		this.nbpmax = 1;
	}

	// Constructeur 2 --- Particule dont l'image varie  //
	public Particule(String nom, int x, int y, int tps, int nbpmax) {
		this.nom = nom;
		this.x = x; this.y = y;

		this.icoParticle = new ImageIcon(getClass().getResource("/images/particles/"+this.nom+"1.png"));
		this.imgParticle = this.icoParticle.getImage();

		this.compteur = 0;

		this.tpsaffiche =tps;

		this.type = 2;
		this.nbp = 1;
		this.nbpmax = nbpmax;
	}


	// GETTERS //

	public String getNom() {return this.nom;}

	public int getX() {return x;}
	public int getY() {return y;}

	public Image getImgParticle() {return imgParticle;}

	// SETTERS //

	// MÉTHODES //

	public Image affiche() {
		this.compteur ++;

		if(this.type == 1 ) {
			if(this.compteur > this.tpsaffiche) {
				Main.map.removeparticules.add(this);
			}
		}

		if(this.type == 2) {
			if (this.compteur > this.tpsaffiche) {
				this.nbp ++;
				this.compteur = 0;
			}
			if (this.nbp > this.nbpmax) {
				Main.map.removeparticules.add(this);
			}
			this.icoParticle = new ImageIcon(getClass().getResource("/images/particles/"+this.nom+ this.nbp +".png"));
			this.imgParticle = this.icoParticle.getImage();

		}



		return this.imgParticle;
	}




}
