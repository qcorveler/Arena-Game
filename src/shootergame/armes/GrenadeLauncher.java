package shootergame.armes;

import java.util.Random;

import shootergame.audio.Audio;
import shootergame.balles.Grenade;
import shootergame.jeu.Main;
import shootergame.particules.Particule;
import shootergame.personnages.Shooter;

public class GrenadeLauncher extends Arme {

	// ATTRIBUTS //

	private static final int LARGEURB = 20, HAUTEURB = 19;	// Largeur et Hauteur de la balle
	private static final int xB = 14, yB = 5;				// Position de la balle dans l'image

	// CONSTRUCTEUR //

	public GrenadeLauncher(Shooter shooter) {
		super("GrenadeLauncher", shooter);

		super.dmg = 150;

		super.recharge = 80; // temps de recharge de l'arme

		super.recul = 15; // Recul du shooter (3 faible recul, 50 Très gros recul)

		super.vitesseB = 5;

		super.munitions = 8; 	// Munitions
		super.munitions_MAX = super.munitions;

	}

	// GETTERS //

	public int getLargeurB() {return GrenadeLauncher.LARGEURB;}
	public int getHauteurB() {return GrenadeLauncher.HAUTEURB;}
	public int getXB() {return GrenadeLauncher.xB;}
	public int getYB() {return GrenadeLauncher.yB;}

	// MÉTHODES //



	@Override
	public int getX() {
		int x;
		if(this.shooter.isVersDroite()) {
			x = this.shooter.getX() + 40;
			if (this.shooter.isShoot() && this.shooter.getCompteurShoot() < 20) {
				x = x - 5;
			}
		}
		else {
			x =  this.shooter.getX() - 30;
			if (this.shooter.isShoot() && this.shooter.getCompteurShoot() < 20) {
				x = x +5 ;
			}
		}

		return x;
	}

	@Override
	public int getY() {return this.shooter.getY() + 5;}


	@Override
	public void shoot() {
		if(!this.shooter.hasInfiniteMunitions()) {
			this.munitions--;
		}
		int x, y, vi; Grenade b; // position initiale de la balle, vitesse de la balle, balle
		Random dev = new Random();
		double alpha = Math.PI/4; // angle en radian

		if (this.shooter.isVersDroite()) {
			x = this.getX()+10; y = this.getY()-10;		// position initiale de la balle par rapport à l'arme
			vi = this.vitesseB;							// vitesse de la balle
			b = new Grenade(this.nom, x, y, GrenadeLauncher.LARGEURB, GrenadeLauncher.HAUTEURB, this.dmg, GrenadeLauncher.xB, GrenadeLauncher.yB, vi, alpha, this.shooter);
			b.setVersDroite(true);
			int flash = dev.nextInt(10);
			if(flash > 10) { // flash est forcément inférieur à 10, donc on affiche toujours la grosse particule
				Main.map.particules.add(new Particule("45px", x-30 , y-20 , 1));
			}else {
				Main.map.particules.add(new Particule("65px", x-23 , y-10 , 1));
			}
		}
		else {
			x = this.getX()-10; y = this.getY()-10; 	 // position initiale de la balle par rapport à l'arme
			vi = -this.vitesseB; 						 // vitesse de la balle
			b = new Grenade(this.nom, x, y, GrenadeLauncher.LARGEURB, GrenadeLauncher.HAUTEURB, this.dmg, GrenadeLauncher.xB, GrenadeLauncher.yB, vi, alpha, this.shooter);
			b.setVersDroite(false);
			int flash = dev.nextInt(10);
			if(flash > 10) {
				Main.map.particules.add(new Particule("45px", x + 15, y + 15, 1));
			}else {
				Main.map.particules.add(new Particule("65px", x - 5, y -10, 1));
			}
		}
		Main.map.balles.add(b);

		Audio.playSound("gun_launch");
	}


	@Override
	public GrenadeLauncher copy() {return new GrenadeLauncher(this.getShooter());}




}
