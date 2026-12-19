package shootergame.armes;

import java.awt.Image;

import javax.swing.ImageIcon;

import shootergame.personnages.Shooter;

public abstract class Arme {

	// ATTRIBUTS //

	protected String nom;

	protected ImageIcon icoArme;
	protected Image imgArme;

	protected Shooter shooter;

	protected int dmg; // Dégâts de l'arme

	protected int recharge; // tps de recharge (tps entre 2 tirs)

	protected int recul; // Recul de l'arme, compris entre 4 (petit recul) et 50 (très gros recul) (on peut mettre plus mais ça serait abusé)
	// /!\ doit être adapté avec le tps de recharge pour que le shooter ait le tps de finir sont recul avant de tirer à nouveau /!\ //

	protected int vitesseB; // vitesse de la balle

	protected int munitions;
	protected int munitions_MAX;

	protected boolean surchauffe;
	protected int compteursurchauffe;

	// CONSTRUCTEUR //

	public Arme(String nom, Shooter shooter) {
		this.nom = nom;
		this.shooter = shooter;
		this.icoArme = new ImageIcon(getClass().getResource("/images/armes/"+this.nom+"Droite.png"));
		this.imgArme = this.icoArme.getImage();

	}

	public Arme(Arme a) { // Constructeur de copie
		this.nom = a.getNom();
		this.shooter = a.getShooter();
		this.dmg = a.getDmg();
		this.recharge = a.getRecharge();
		this.recul = a.getRecul();
		this.vitesseB = a.getVitesseB();
		this.munitions = a.getMunitions();
		this.munitions_MAX = a.getMunitions_MAX();

	}

	// GETTERS //

	public Image getImgArme() {return this.imgArme;}
	public Shooter getShooter() {return this.shooter;}
	public String getNom() {return this.nom;}
	public int getRecharge() {return this.recharge;}
	public int getRecul() {return this.recul;}

	public int getMunitions() {return this.munitions;}
	public int getMunitions_MAX() {return this.munitions_MAX;}
	public boolean hasMunitions() {return this.munitions > 0;}

	public int getDmg() {return dmg;}

	public int getVitesseB() {return vitesseB;}

	public boolean surchauffe() {return this.surchauffe;}



	// SETTERS //

	public void setShooter(Shooter shooter) {this.shooter = shooter;}
	public void setSurchauffe(int t) {this.compteursurchauffe = t;}

	// MÉTHODES //



	public Image carryWeapon() {

		ImageIcon ico;
		Image img;
		String str;


		if(this.shooter.isVersDroite()) {str = "/images/armes/"+this.nom+"Droite.png";}
		else {str = "/images/armes/"+this.nom+"Gauche.png";}

		// Affichage de l'arme //
		ico = new ImageIcon(getClass().getResource(str));
		img = ico.getImage();
		return img;
	}

	public boolean equals(Arme a) {
		return this.nom.equals(a.getNom());
	}

	public abstract int getX();

	public abstract int getY();

	public abstract void shoot();

	public abstract Arme copy();


}
