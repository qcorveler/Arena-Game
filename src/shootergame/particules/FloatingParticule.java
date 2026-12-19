package shootergame.particules;

import java.awt.Image;

import shootergame.jeu.Main;

public class FloatingParticule extends Particule {

	private int vitesse;
	private int hauteur;

	private final int YI;

	public FloatingParticule(String nom, int x, int y, int tps, int vitesse, int hauteur) {
		super(nom, x, y, tps);

		this.vitesse = vitesse;
		this.hauteur = hauteur;

		this.YI = this.y;
	}

	@Override
	public Image affiche() {
		this.compteur ++;
		this.y = (int)(this.hauteur*Math.cos(this.vitesse*0.05*this.compteur)) + this.YI;

		if(this.compteur > this.tpsaffiche) {
			Main.map.removeparticules.add(this);
		}

		return this.imgParticle;
	}

}
