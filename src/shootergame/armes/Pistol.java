package shootergame.armes;

import java.util.Random;

import shootergame.audio.Audio;
import shootergame.balles.Bullet;
import shootergame.jeu.Main;
import shootergame.particules.Particule;
import shootergame.personnages.Shooter;

public class Pistol extends Arme {

	// ATTRIBUTS //

	private static final int LARGEURB = 21, HAUTEURB = 13;	// Largeur et Hauteur de la balle
	private static final int xB = 38, yB = 30;				// Position de la balle dans l'image


	// CONSTRUCTEURS //

	public Pistol(Shooter shooter) {

		super("Pistol", shooter);

		super.dmg = 20;

		super.recharge = 22; // tps de recharge de l'arme

		super.recul = 3; // Recul du shooter (3 faible recul, 50 Très gros recul)

		super.vitesseB = 15;

		super.munitions = -1; 	// Munitions infinies pour le pistol
		super.munitions_MAX = -1;


	}

	// GETTERS //

	public int getLargeurB() {return Pistol.LARGEURB;}
	public int getHauteurB() {return Pistol.HAUTEURB;}
	public int getXB() {return Pistol.xB;}
	public int getYB() {return Pistol.yB;}


	// MÉTHODES //

	@Override
	public int getX() { // renvoie la position de l'arme par rapport au shooter afin de bien l'afficher au bon endroit

		int x;
		if(this.shooter.isVersDroite()) {
			x = this.shooter.getX() + 48;
			if (this.shooter.isShoot() && this.shooter.getCompteurShoot() < 10) {
				x = x - 5;
			}
		}
		else {
			x =  this.shooter.getX() - 18;
			if (this.shooter.isShoot() && this.shooter.getCompteurShoot() < 10) {
				x = x +5 ;
			}
		}

		return x;
	}

	@Override
	public int getY() {return this.shooter.getY() + 12;}

	@Override
	public void shoot() {

		int x, y, dx, dy; Random dev; Bullet b; // position initiale de la balle, vitesse de la balle, balle
		dev = new Random();
		int disp = 2; // dispersion pour le pistol
		if (super.shooter.isMarche()){
			disp = 4;
		}

		dy = dev.nextInt(2*disp+1) - disp;			  	// Un entier aléatoire entre -2 et 2
		if (this.shooter.isVersDroite()) {
			x = this.getX()-40; y = this.getY()-40;		 // position initiale de la balle par rapport à l'arme
			dx = this.vitesseB;							 // vitesse de la balle
			b = new Bullet(this.nom, x, y, Pistol.LARGEURB, Pistol.HAUTEURB, this.dmg, dx, Pistol.xB, Pistol.yB, dy, this.shooter);
			b.setVersDroite(true);
			int flash = dev.nextInt(10);
			if(flash > 5) {
				Main.map.particules.add(new Particule("45px", x + 30, y + 25, 1));
			}else {
				Main.map.particules.add(new Particule("65px", x + 20, y + 15, 1));
			}
		}
		else {
			x = this.getX()-35; y = this.getY() -40; 	 // position initiale de la balle par rapport à l'arme
			dx = -this.vitesseB; 						 // vitesse de la balle
			b = new Bullet(this.nom, x, y, Pistol.LARGEURB, Pistol.HAUTEURB, this.dmg, dx, Pistol.xB, Pistol.yB, dy, this.shooter);
			b.setVersDroite(false);
			int flash = dev.nextInt(10);
			if(flash > 5) {
				Main.map.particules.add(new Particule("45px", x + 20, y + 25, 1));
			}else {
				Main.map.particules.add(new Particule("65px", x + 10, y + 15, 1));
			}
		}
		Main.map.balles.add(b);

		Audio.playSound("gun_pistol");
	}

	@Override
	public Pistol copy() {
		return new Pistol(this.getShooter());
	}

}
