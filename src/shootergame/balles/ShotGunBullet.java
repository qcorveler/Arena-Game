package shootergame.balles;

import java.awt.Image;

import javax.swing.ImageIcon;

import shootergame.audio.Audio;
import shootergame.bloc.Bloc;
import shootergame.jeu.Main;
import shootergame.particules.Particule;
import shootergame.personnages.Shooter;

public class ShotGunBullet extends Balle {

	// ATTRIBUTS //
		private int dx; // Déplacement x
		private int dy; // Déplacement y (déviation de la balle)

		private int compteurtempoy;
		private int tempoy; // Pour augmenter la précision

		private int compteur;


	// CONSTRUCTEUR //
	public ShotGunBullet(String nom, int x, int y, int largeur, int hauteur, int dmg, int dx, int xB, int yB, int dy, Shooter shooter) {
		super(nom, x, y, largeur, hauteur, dmg, xB, yB, shooter);

		this.dx = dx; this.dy = dy;

		this.compteurtempoy = 0;
		this.tempoy = 5;
		this.compteur = 0;
	}

	// GETTERS //

	public int getDx() {return dx;}

	// SETTERS //

	public void setDx(int dx) {this.dx = dx;}

	public void setTempoY(int y) {this.tempoy = y;}

	// MÉTHODES //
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

		this.compteur++;
		if(this.compteur%2 == 0) { this.dmg--;} // Si le reste de la division euclidienne de compteur par 2 est 0 (autrement si compeur est divisible par 2)
		if(this.compteur > 20) { //Disparition si on s'éloigne trop
			this.dx=0;
			Main.map.removeballes.add(this);

			// Particule lors de la disparition
			Particule p = new Particule("impact", this.x + this.xB, this.y + this.yB, 10, 4);
			Main.map.particules.add(p);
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
