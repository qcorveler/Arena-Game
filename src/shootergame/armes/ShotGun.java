package shootergame.armes;

import java.util.Random;

import shootergame.audio.Audio;
import shootergame.balles.ShotGunBullet;
import shootergame.jeu.Main;
import shootergame.particules.Particule;
import shootergame.personnages.Shooter;

public class ShotGun extends Arme {

	// ATTRIBUTS //

	private static final int LARGEURB = 31, HAUTEURB = 19;	// Largeur et Hauteur de la balle
	private static final int xB = 57, yB = 45;				// Position de la balle dans l'image

	// Constructeur //
	public ShotGun(Shooter shooter) {
		super("Shotgun", shooter);

		super.dmg = 55;

		super.recharge = 50; // tps de recharge de l'arme

		super.recul = 12; // Recul du shooter (3 faible recul, 50 Très gros recul)

		super.vitesseB = 12;

		super.munitions = 16; 	// Munitions infinies pour le pistol
		super.munitions_MAX = 16;

	}

	// GETTERS //


	public int getLargeurB() {return ShotGun.LARGEURB;}
	public int getHauteurB() {return ShotGun.HAUTEURB;}
	public int getXB() {return ShotGun.xB;}
	public int getYB() {return ShotGun.yB;}


	@Override
	public int getX() {
		int x;
		if(this.shooter.isVersDroite()) {
			x = this.shooter.getX() + 48;
			if (this.shooter.isShoot() && this.shooter.getCompteurShoot() < 10) {
				x = x - 5;
			}
		}
		else {
			x =  this.shooter.getX() - 23;
			if (this.shooter.isShoot() && this.shooter.getCompteurShoot() < 10) {
				x = x +5 ;
			}
		}

		return x;
	}

	@Override
	public int getY() {return this.shooter.getY() + 12;}

	// MÉTHODES //

	@Override
	public void shoot() {

		if(super.hasMunitions()) {
			if(!this.shooter.hasInfiniteMunitions()) {
				super.munitions -= 1;
			}
		}
		int x, y, dx, dy; Random dev; ShotGunBullet b1; ShotGunBullet b2; // position initiale de la balle, vitesse de la balle, balle
		dev = new Random();
		int disp = 8; // dispersion pour le shotgun
		if (super.shooter.isMarche()){
			disp *= 2;
		}

		dy = dev.nextInt(2*disp+1) - disp;			  	// Un entier aléatoire entre -2 et 2
		if (this.shooter.isVersDroite()) {
			x = this.getX()-60; y = this.getY()-65;		 // position initiale de la balle par rapport à l'arme
			dx = this.vitesseB;							 // vitesse de la balle
			b1 = new ShotGunBullet(this.nom, x, y, ShotGun.LARGEURB, ShotGun.HAUTEURB, this.dmg, dx, ShotGun.xB, ShotGun.yB, dy, this.shooter);
			b1.setVersDroite(true);

			dy = dev.nextInt(2*disp+1) - disp;
			b2 = new ShotGunBullet(this.nom, x, y, ShotGun.LARGEURB, ShotGun.HAUTEURB, this.dmg, dx, ShotGun.xB, ShotGun.yB, dy, this.shooter);
			b2.setVersDroite(true);
			int flash = dev.nextInt(10);
			if(flash > 5) {
				Main.map.particules.add(new Particule("45px", x + 40, y + 50, 1));
			}else {
				Main.map.particules.add(new Particule("65px", x + 30, y + 40, 1));
			}
		}
		else {
			x = this.getX()-20; y = this.getY() -65; 	 // position initiale de la balle par rapport à l'arme
			dx = -this.vitesseB; 						 // vitesse de la balle
			b1 = new ShotGunBullet(this.nom, x, y, ShotGun.LARGEURB, ShotGun.HAUTEURB, this.dmg, dx, ShotGun.xB, ShotGun.yB, dy, this.shooter);
			b1.setVersDroite(false);

			dy = dev.nextInt(2*disp+1) - disp;
			b2 = new ShotGunBullet(this.nom, x, y, ShotGun.LARGEURB, ShotGun.HAUTEURB, this.dmg, dx, ShotGun.xB, ShotGun.yB, dy, this.shooter);
			b2.setVersDroite(false);
			int flash = dev.nextInt(10);
			if(flash > 5) {
				Main.map.particules.add(new Particule("45px", x + 5, y + 50, 1));
			}else {
				Main.map.particules.add(new Particule("65px", x - 5, y + 40, 1));
			}
		}
		Main.map.balles.add(b1);
		Main.map.balles.add(b2);

		Audio.playSound("gun_shotgun");
	}

	@Override
	public ShotGun copy() {return new ShotGun(this.getShooter());}

}
