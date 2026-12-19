package shootergame.armes;

import java.util.Random;

import shootergame.audio.Audio;
import shootergame.balles.Bullet;
import shootergame.jeu.Main;
import shootergame.particules.Particule;
import shootergame.personnages.Shooter;

public class DoublePistol extends Arme {

	private final int LARGEURB = 21, HAUTEURB = 13;	// Largeur et Hauteur de la balle
	private final int xB = 38, yB = 30;				// Position de la balle dans l'image

	public DoublePistol(Shooter shooter) {
		super("DoublePistol", shooter);

		super.dmg = 20;

		super.recharge = 18; // tps de recharge de l'arme

		super.recul = 0; // Recul du shooter (3 faible recul, 50 Très gros recul)

		super.vitesseB = 15;

		super.munitions_MAX = 60;
		super.munitions = this.munitions_MAX;

	}

	// GETTERS //
	public int getLargeurB() {return this.LARGEURB;}
	public int getHauteurB() {return this.HAUTEURB;}
	public int getXB() {return this.xB;}
	public int getYB() {return this.yB;}

	// MÉTHODES //

	@Override
	public int getX() {
		int x;
		if(this.shooter.isVersDroite()) {
			x =  this.shooter.getX() - 18;
			if (this.shooter.isShoot() && this.shooter.getCompteurShoot() < 10) {
				x = x + 2 ;
			}
		}else {
			x =  this.shooter.getX() - 22;
			if (this.shooter.isShoot() && this.shooter.getCompteurShoot() < 10) {
				x = x + 2 ;
			}
		}
		return x;
	}


	@Override
	public int getY() {return this.shooter.getY() + 8;}


	@Override
	public void shoot() {
		if(super.hasMunitions()) {
			if(!this.shooter.hasInfiniteMunitions()) {
				super.munitions -= 2;
			}
			int x1, y1; Bullet b1; 	// position initiale de la balle 1
			int x2, y2; Bullet b2; 	// position initiale de la balle 2
			int dx, dy;			 	// vitesses de la balle

			Random dev = new Random();
			int disp = 2; // dispersion pour le double pistol
			if (super.shooter.isMarche()){
				disp = 4;
			}
			dy = dev.nextInt(2*disp+1) - disp;			  	// Un entier aléatoire entre -2 et 2

			x1 = this.getX() + 35; y1 = this.getY()-40;		 // position initiale de la balle par rapport à l'arme
			dx = this.vitesseB;							 // vitesse de la balle
			b1 = new Bullet(this.nom, x1, y1, this.LARGEURB, this.HAUTEURB, this.dmg, dx, this.xB, this.yB, dy, this.shooter); // La balle 1 est celle qui va vers la droite
			b1.setVersDroite(true);
			int flash = dev.nextInt(10);
			if(flash > 5) {
				Main.map.particules.add(new Particule("45px", x1 + 30, y1 + 25, 1));
			}else {
				Main.map.particules.add(new Particule("65px", x1 + 20, y1 + 15, 1));
			}

			x2 = this.getX()-40; y2 = this.getY() -40; 	 // position initiale de la balle par rapport à l'arme
			dx = -this.vitesseB; 						 // vitesse de la balle
			b2 = new Bullet(this.nom, x2, y2, this.LARGEURB, this.HAUTEURB, this.dmg, dx, this.xB, this.yB, dy, this.shooter);
			b2.setVersDroite(false);
			if(flash > 5) {
				Main.map.particules.add(new Particule("45px", x2 + 20, y2 + 25, 1));
			}else {
				Main.map.particules.add(new Particule("65px", x2 + 10, y2 + 15, 1));
			}

			Main.map.balles.add(b1);
			Main.map.balles.add(b2);

			Audio.playSound("gun_pistol");
		}
	}

	@Override
	public DoublePistol copy() {
		return new DoublePistol(this.getShooter());
	}

}
