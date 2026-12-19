package shootergame.items;

import java.awt.Image;
import java.util.Random;

import javax.swing.ImageIcon;

import shootergame.armes.Arme;
import shootergame.audio.Audio;
import shootergame.jeu.Coordinate;
import shootergame.jeu.Main;
import shootergame.personnages.Shooter;

public class Chest extends Item {

	// ATTRIBUTS //

	private int id;
	private static int i = 1;
	public int timer;


	// CONSTRUCTEUR //
	public Chest() {
		super("chest", -150, -150);

		super.largeur = 37;
		super.hauteur = 36;

		super.xi = 42;
		super.yi = 35;

		this.gray = true;

		this.id = Chest.i;
		Chest.i++;
	}

	// GETTERS //

	public int getId() {return this.id;}

	// SETTERS //
	public void hide() {this.hidden = true;}
	// MÉTHODES //

	@Override
	public Image affiche() {
		ImageIcon ico;
		Image img;
		int nb = 1;

		// Gestion du timer
		if(super.hidden) { // si il est caché, on compte jusqu'à le faire apparaître
			this.timer ++;
			if(this.timer > this.id * 1000) {
				this.hidden = false;
				Random r = new Random();

				int i = r.nextInt(Main.map.blocs.size()); // On tire un bloc au hasard dans la liste de bloc
				while(Main.map.blocs.get(i).isCeiling()) {
					i = r.nextInt(Main.map.blocs.size());
				}
				Coordinate pos = Main.map.blocs.get(i).RandomPos();
				while(Itemthere(pos)) {
					i = r.nextInt(Main.map.blocs.size()); // On retire un bloc au hasard dans la liste de bloc
					while(Main.map.blocs.get(i).isCeiling()) {
						i = r.nextInt(Main.map.blocs.size());
					}
					pos = Main.map.blocs.get(i).RandomPos();
				}

				int x = pos.getX() - super.getXi();
				int y = pos.getY() - this.getHauteur() - super.getYi();

				this.setPos(x, y); // On fixe la position du coffre aléatoire
				Audio.playSound("ItemApparition");
			}
		}

		if(!this.hidden&&!this.gray) {
			super.compteur ++;
			nb = super.compteur/10 +1;
			if(super.compteur >= 40) {super.compteur = -10; nb = 1;}
//			if (this.compteur < 20) {nb = 1;}//		else if (this.compteur < 40) {nb = 2;}//		else if (this.compteur < 60) {nb = 3;}//		else if (this.compteur < 80) {nb = 4;}//		else {this.compteur = 0; nb = 1;}
		}else if(this.gray && !this.hidden) {
			super.compteur ++;
			nb = 0;
			if (super.compteur >= 500) {
				super.compteur = -10;
				this.gray = false;
				}
		}else{
			this.setX(-150);
			this.setY(-150);
		}
		ico = new ImageIcon(getClass().getResource("/images/items/"+this.getNom()+"_"+nb+".png"));
		img = ico.getImage();
		return img;
	}

	@Override
	public void looted(Shooter S) {
		if(!this.isHidden() && !this.gray) {
			Random r = new Random();
			int i = r.nextInt(Main.map.armes.size()); // On tire au hasard une arme dans la liste d'arme

			while(S.getArme().equals(Main.map.armes.get(i))) { // Si c'est la même arme
				i = r.nextInt(Main.map.armes.size()); // On retire au hasard une arme dans la liste d'arme
			}

			Arme a = Main.map.armes.get(i).copy();

			a.setShooter(S); S.setArme(a);

			this.hide(); this.gray = true; this.timer = 0;

			Audio.playSound("loot");
		}
	}



}
