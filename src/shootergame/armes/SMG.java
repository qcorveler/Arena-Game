package shootergame.armes;

import java.util.Random;

import shootergame.audio.Audio;
import shootergame.balles.Bullet;
import shootergame.jeu.Main;
import shootergame.particules.Particule;
import shootergame.personnages.Shooter;

public class SMG extends Arme {

	// ATTRIBUTS //

	private static final int LARGEURB = 21, HAUTEURB = 13;	// Largeur et Hauteur de la balle
	private static final int xB = 38, yB = 30;				// Position de la balle dans l'image


	// Constructeur
	public SMG(Shooter shooter) {
		super("SMG", shooter);

		super.dmg = 20;

		super.recharge = 10; // tps de recharge de l'arme

		super.recul = 4; // Recul du shooter (3 faible recul, 50 Très gros recul)

		super.vitesseB = 15;

		super.munitions = 35;
		super.munitions_MAX = 35;

		super.compteursurchauffe = 0;

		super.surchauffe = true;
	}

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
			x =  this.shooter.getX() - 25;
			if (this.shooter.isShoot() && this.shooter.getCompteurShoot() < 10) {
				x = x +5 ;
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
				super.munitions -= 1;
			}
		}
		int x, y, dx, dy; Random dev; Bullet b; // position initiale de la balle, vitesse de la balle, balle
		dev = new Random();

		super.compteursurchauffe += 2;

		int disp = (int) (0.2*(this.compteursurchauffe*this.compteursurchauffe)); // dispersion pour le pistol
		disp = Math.max(disp, 2);
		disp = Math.min(disp, 15);

		if (super.shooter.isMarche()){
			disp *= 1.3;
		}

		dy = - (int) (dev.nextInt((int) (disp*1.5)) - 0.1*disp);			  	// Un entier aléatoire entre -2 et 2
		if (this.shooter.isVersDroite()) {
			x = this.getX()-40; y = this.getY()-40;		 // position initiale de la balle par rapport à l'arme
			dx = this.vitesseB;							 // vitesse de la balle
			b = new Bullet(this.nom, x, y, SMG.LARGEURB, SMG.HAUTEURB, this.dmg, dx, SMG.xB, SMG.yB, dy, this.shooter);
			b.setVersDroite(true);
			b.setTempoY(6);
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
			b = new Bullet(this.nom, x, y, SMG.LARGEURB, SMG.HAUTEURB, this.dmg, dx, SMG.xB, SMG.yB, dy, this.shooter);
			b.setVersDroite(false);
			b.setTempoY(6);
			int flash = dev.nextInt(10);
			if(flash > 5) {
				Main.map.particules.add(new Particule("45px", x + 20, y + 25, 1));
			}else {
				Main.map.particules.add(new Particule("65px", x + 10, y + 15, 1));
			}
		}
		Main.map.balles.add(b);

		Audio.playSound("gun_smg");
	}

	@Override
	public SMG copy() {return new SMG(this.getShooter());}

}
