package shootergame.balles;

import java.awt.Image;

import javax.swing.ImageIcon;

import shootergame.audio.Audio;
import shootergame.bloc.Bloc;
import shootergame.jeu.Main;
import shootergame.jeu.Player;
import shootergame.particules.Particule;
import shootergame.personnages.Shooter;

public class Grenade extends Balle{

	// ATTRIBUTS //

	private int vi; // Vitesse initiale de la balle
	private double alpha; // Angle de départ (avec l'axe x)

	private int tps; // Temps en l'air
	private int nbrebonds; // Nombre de rebonds

	private boolean fall; // retourne vrai si la grenade tombe depuis longtemps

	private int xi, yi; // Position initiale de la grenade

	private int tp; // 0 si la balle ne s'est jamais tp, 1 si c'est arrivé

	// CONSTRUCTEUR //

	public Grenade(String nom, int x, int y, int largeur, int hauteur, int dmg, int xB, int yB, int vi, double alpha, Shooter shooter) {
		super(nom, x, y, largeur, hauteur, dmg, xB, yB, shooter);
		this.vi = vi; this.alpha = alpha;
		this.tps = 0;
		this.nbrebonds = 0;

		this.fall = false;

		this.xi = x; this.yi = y;

		this.tp = 0;

		super.explosive = true;
	}

	// GETTERS //



	// SETTERS //


	public void setTps(int y) {this.tps= y;}

	// MÉTHODES //

	public int getYsol() {

		if(this.tp == 1) {
			return Main.map.blocs.get(4).getY();
		}
		int t = this.tps-1;
		int y = 5000;
		for (Bloc b : Main.map.blocs){
			if(this.x + this.xB < b.getX() + b.getLargeur() && this.x+this.xB + this.largeur > b.getX()) {
				if(b.getY() > this.hauteur + this.yB  +(int)(-this.tp*765 + this.yi + 0.125*t*t - Math.abs(this.vi)*Math.sin(this.alpha)*t)) {
					y = Math.min(b.getY(), y);
				}
			}
		}
		return y;
	}

	public boolean isFalling() {
		if(this.tps>53 && this.vi !=0) {
			this.fall = true;
			this.nbrebonds = 0;
		}

		return this.fall;
	}

	@Override
	public void contact(Bloc bloc) {

		if(this.contactDroite(bloc)) {

			this.xi = this.x;
			this.yi = this.y;
			this.tp = 0;

			this.vi = -2;

			this.alpha = -Math.PI/6;

			this.tps = 0;
			this.nbrebonds=2;

			this.setVersDroite(false);


		}
		else if(this.contactGauche(bloc)) {

			this.xi = this.x;
			this.yi = this.y;
			this.tp = 0;

			this.vi = 2;

			this.alpha = -Math.PI/6;

			this.tps = 0;
			this.nbrebonds=2;

			this.setVersDroite(true);

		}
		else if(this.contactDessous(bloc)) {

			this.xi = this.x;
			this.yi = this.y;

			this.tp = 0;

			if(this.isFalling()) {
				if(this.versDroite) {this.vi = Math.max(0, 6-this.nbrebonds);}
				else {this.vi = Math.min(0,-6 + this.nbrebonds);}
				this.alpha = 12*Math.PI/25;
			}else {
				if(this.versDroite) {this.vi = Math.max(0, 4-this.nbrebonds);}
				else {this.vi = Math.min(0,-4 + this.nbrebonds);}
				this.alpha = Math.PI/3;
			}

			this.tps = 0;
			this.nbrebonds++;
		}
		else if(this.contactDessus(bloc)) {

			this.y = y + 15;

			this.xi = this.x;
			this.yi = this.y;
			this.tp = 0;

			if(this.versDroite) {this.vi = 1;}
			else {this.vi = -1;}

			this.alpha = -Math.PI/10;

			this.tps = 0;
			this.nbrebonds++;
		}


	}


	@Override
	public void explose() {
		for (Player p : Main.joueurs) {
			if(p.getShooter().getDistance(this) < 170) {
				double dmg = 10 + 6000/p.getShooter().getDistance(this);
				if(!p.getShooter().isImune()) {p.getShooter().hurt((int)dmg, this.shooter);}
			}
		}
		// particules
		int xp = this.x + this.xB + this.largeur/2; int yp = this.y + this.yB + this.hauteur/2 ; // position du centre de l'explosion
		Particule p1 = new Particule("100px", xp-50, yp-50, 2); // Particule fixe centrale
		Particule p2 = new Particule("impact", xp + 25, yp - 43, 10, 4); // Particules mobiles 	(60)
		Particule p3 = new Particule("impact", xp - 25, yp - 43, 10, 4); //						(120)
		Particule p4 = new Particule("impact", xp -50 , yp	, 10, 4); //						(180)
		Particule p5 = new Particule("impact", xp + 25, yp + 43, 10, 4); //						(-60)
		Particule p6 = new Particule("impact", xp - 25, yp + 43, 10, 4); //						(-120)
		Particule p7 = new Particule("impact", xp + 50, yp, 10, 4); 	//						(0)

		// Ajout des particules
		Main.map.particules.add(p1);
		Main.map.particules.add(p2);
		Main.map.particules.add(p3);
		Main.map.particules.add(p4);
		Main.map.particules.add(p5);
		Main.map.particules.add(p6);
		Main.map.particules.add(p7);

		Audio.playSound("GrenadeExplosion");
	}

	@Override
	public Image deplacementBullet() {

		this.fall = this.isFalling();
		this.tps++;


		// Déplacement en cloche
		this.x = (int)(this.xi + 2*this.vi*Math.cos(this.alpha)*this.tps);

		if((int)(this.hauteur + this.yB -this.tp*765 + this.yi + 0.125*this.tps*this.tps - Math.abs(this.vi)*Math.sin(this.alpha)*this.tps) < this.getYsol()) { // Si le prochain déplacement passe à travers le sol
			this.y = (int)(-this.tp*765 + this.yi + 0.125*this.tps*this.tps - Math.abs(this.vi)*Math.sin(this.alpha)*this.tps ); //0.125*this.tps*this.tps - Math.abs(this.vi)*Math.sin(this.alpha)*this.tps
		}else {
			this.y = this.getYsol()-this.yB-this.hauteur;

			this.xi = this.x;
			this.yi = this.y;

			this.tps = 0;
//			this.nbrebonds++;

//			if(this.isFalling()) {
//				if(this.versDroite) {this.vi = Math.max(0, 7-this.nbrebonds);}
//				else {this.vi = Math.min(0,-7 + this.nbrebonds);}
//				this.alpha = 12*Math.PI/25;
//			}else {
//				if(this.versDroite) {this.vi = Math.max(0, 5-this.nbrebonds);}
//				else {this.vi = Math.min(0,-5 + this.nbrebonds);}
//				this.alpha = Math.PI/3;
//			}
		}


		//TÉLÉPORTATION EN HAUT
		if(this.y > 715) {this.y = -50; this.tp = 1;}

		// EXPLOSION
		if(this.tps > 250 || this.nbrebonds > 30) {
			Main.map.removeballes.add(this);
			this.explose();
		}


		// Affichage de l'image
		ImageIcon ico;
		Image img;
		String str = "/images/balles/"+this.nom+"Bullet.png";

		ico = new ImageIcon(getClass().getResource(str));
		img = ico.getImage();
		return img;
	}


}
