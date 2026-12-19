package shootergame.armes;

import java.util.Random;

import shootergame.audio.Audio;
import shootergame.balles.HealBullet;
import shootergame.jeu.Main;
import shootergame.particules.Particule;
import shootergame.personnages.Shooter;

public class HealGun extends Arme {

	// ATTRIBUTS //

	private static final int LARGEURB = 21, HAUTEURB = 13;	// Largeur et Hauteur de la balle
	private static final int xB = 38, yB = 30;				// Position de la balle dans l'image

	private int heal;
	// CONSTRUCTEUR //

	public HealGun(Shooter shooter) {
		super("HealGun", shooter);

		super.dmg = 14;

		super.recharge = 18; // tps de recharge de l'arme

		super.recul = 3; // Recul du shooter (3 faible recul, 50 Très gros recul)

		super.vitesseB = 13;

		super.munitions = 40; 	// Munitions infinies pour le pistol
		super.munitions_MAX = 40;

		this.heal = 8;
	}

	// GETTERS //

	public int getLargeurB() {return HealGun.LARGEURB;}
	public int getHauteurB() {return HealGun.HAUTEURB;}
	public int getXB() {return HealGun.xB;}
	public int getYB() {return HealGun.yB;}
	public int getHeal() {return this.heal;}

	@Override
	public int getX() {// renvoie la position de l'arme par rapport au shooter afin de bien l'afficher au bon endroit

		int x;
		if(this.shooter.isVersDroite()) {
			x = this.shooter.getX() + 45;
			if (this.shooter.isShoot() && this.shooter.getCompteurShoot() < 10) {
				x = x - 5;
			}
		}
		else {
			x =  this.shooter.getX() - 28;
			if (this.shooter.isShoot() && this.shooter.getCompteurShoot() < 10) {
				x = x +5 ;
			}
		}

		return x;
	}

	@Override
	public int getY() {return this.shooter.getY() + 2;}



	@Override
	public void shoot() {
		//MUNITION
		if(!this.shooter.hasInfiniteMunitions()) {
			super.munitions -= 1;
		}

		// HEAL
		if(this.shooter.getPV() < this.shooter.getPV_MAX()) {
			this.shooter.setPV(this.shooter.getPV()+this.heal);
			this.shooter.setPV_blanc(this.shooter.getPV());
			if(this.shooter.getPV()> this.shooter.getPV_MAX()) {
				this.shooter.setPV(this.shooter.getPV_MAX());
				this.shooter.setPV_blanc(this.shooter.getPV());
			}
		}

		int x, y, dx, dy; Random dev; HealBullet b; // position initiale de la balle, vitesse de la balle, balle
		dev = new Random();
		int disp = 2; // dispersion pour le pistol
		if (super.shooter.isMarche()){
			disp = 4;
		}

		dy = dev.nextInt(2*disp+1) - disp;			  	// Un entier aléatoire entre -2 et 2
		if (this.shooter.isVersDroite()) {
			x = this.getX()-40; y = this.getY()-35;		 // position initiale de la balle par rapport à l'arme
			dx = this.vitesseB;							 // vitesse de la balle
			b = new HealBullet(this.nom, x, y, HealGun.LARGEURB, HealGun.HAUTEURB, this.dmg, dx, HealGun.xB, HealGun.yB, dy, this.heal, this.shooter);
			b.setVersDroite(true);
			int flash = dev.nextInt(10);
			if(flash > 5) {
				Main.map.particules.add(new Particule("45px", x + 43, y + 30, 1));
			}else {
				Main.map.particules.add(new Particule("65px", x + 33, y + 20, 1));
			}
		}
		else {
			x = this.getX()-35; y = this.getY() -35; 	 // position initiale de la balle par rapport à l'arme
			dx = -this.vitesseB; 						 // vitesse de la balle
			b = new HealBullet(this.nom, x, y, HealGun.LARGEURB, HealGun.HAUTEURB, this.dmg, dx, HealGun.xB, HealGun.yB, dy, this.heal, this.shooter);
			b.setVersDroite(false);
			int flash = dev.nextInt(10);
			if(flash > 5) {
				Main.map.particules.add(new Particule("45px", x + 16, y + 30, 1));
			}else {
				Main.map.particules.add(new Particule("65px", x + 6, y + 20, 1));
			}
		}
		Main.map.balles.add(b);

		Audio.playSound("gun_heal");
	}

	@Override
	public HealGun copy() {
		return new HealGun(this.shooter);
	}

}
