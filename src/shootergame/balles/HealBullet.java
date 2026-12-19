package shootergame.balles;

import java.awt.Image;

import javax.swing.ImageIcon;

import shootergame.audio.Audio;
import shootergame.bloc.Bloc;
import shootergame.jeu.Main;
import shootergame.particules.Particule;
import shootergame.personnages.Shooter;

public class HealBullet extends Balle {

	//Attributs
	private int dx; // Déplacement x
	private int dy; // Déplacement y (déviation de la balle)

	private int tempoy; // Pour augmenter la précision

	// Constructeur
	public HealBullet(String nom, int x, int y, int largeur, int hauteur, int dmg, int dx, int xB, int yB, int dy, int heal, Shooter shooter) {
		super(nom, x, y, largeur, hauteur, dmg, xB, yB, shooter);

		this.dx = dx; this.dy = dy;
		this.tempoy = 0;

		super.healing = true;
		super.heal = heal;

	}


	// GETTERS //

	public int getDx() {return dx;}

	// SETTERS //

	public void setDx(int dx) {this.dx = dx;}

	public void setTempoY(int y) {this.tempoy = y;}


	// Méthodes

	@Override
	public void contact(Bloc bloc) {

		// contact horizontal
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

		this.tempoy++;
		if(this.tempoy == 5) {
			this.y = this.y + this.dy;
			this.tempoy = 0;
		}

		// Affichage de l'image
		ImageIcon ico;
		Image img;
		String str = "/images/balles/" + this.nom + "Bullet.png";

		ico = new ImageIcon(getClass().getResource(str));
		img = ico.getImage();
		return img;
	}

	@Override
	public void explose() {}

}
