package shootergame.balles;

import java.awt.Image;

import javax.swing.ImageIcon;

import shootergame.audio.Audio;
import shootergame.bloc.Bloc;
import shootergame.jeu.Main;
import shootergame.particules.Particule;
import shootergame.personnages.Shooter;

public class Bullet extends Balle { // On gère les contacts grâce aux méthodes de la classe personnage

	// ATTRIBUTS //

	private int dx; // Déplacement x
	private int dy; // Déplacement y (déviation de la balle)

	private int compteurtempoy;
	private int tempoy; // Pour augmenter la précision

	// CONSTRUCTEUR //

	public Bullet(String nom, int x, int y, int largeur, int hauteur, int dmg, int dx, int xB, int yB, int dy, Shooter shooter) { // NOM - POSITION D'AFFICHAGE - DIMENSIONS - DÉGÂTS - VITESSE - POSITION DANS L'IMAGE - DÉVIATION

		super(nom, x, y, largeur, hauteur, dmg, xB, yB, shooter);

		this.dx = dx; this.dy = dy;
		this.compteurtempoy = 0;
		this.tempoy = 5;

	}


	// GETTERS //

	public int getDx() {return dx;}

	// SETTERS //

	public void setDx(int dx) {this.dx = dx;}

	public void setTempoY(int y) {this.tempoy = y;}

	// MÉTHODES //

	// contact
	@Override
	public void contact(Bloc bloc) {

		if(this.contactDroite(bloc) || this.contactGauche(bloc) || this.contactDessous(bloc) || this.contactDessus(bloc)) {
			this.dx = 0;
			Main.map.removeballes.add(this);

			Audio.playSound("BulletImpactDirt_BW");

			Particule p;
			if(this.contactDroite(bloc)){p = new Particule ("impact", this.x + this.xB, this.y + this.yB, 10, 4);}
			else if(this.contactGauche(bloc)) {p = new Particule ("impact", this.x + this.xB + 6, this.y + this.yB, 10, 4);}
			else {p = new Particule ("impact", this.x + this.xB, this.y + this.yB, 10, 4);}
			Main.map.particules.add(p);
		}

	}


	@Override
	public Image deplacementBullet() {

		// Déplacement
		this.x = this.x + this.dx;

		this.compteurtempoy++;
		if(this.compteurtempoy == this.tempoy) {
			this.y = this.y + this.dy;
			this.compteurtempoy = 0;
		}

		// Affichage de l'image
		ImageIcon ico;
		Image img;
		String str;

		if (this.versDroite) {str = "/images/balles/" + this.nom + "BulletDroite.png";}
		else {str = "/images/balles/" + this.nom + "BulletGauche.png";}

		ico = new ImageIcon(getClass().getResource(str));
		img = ico.getImage();
		return img;
	}


	@Override
	public void explose() {}
}
