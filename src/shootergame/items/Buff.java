package shootergame.items;

import java.awt.Image;
import java.util.Random;

import javax.swing.ImageIcon;

import shootergame.audio.Audio;
import shootergame.jeu.Coordinate;
import shootergame.jeu.Main;
import shootergame.personnages.Shooter;

public class Buff extends Item {

	/*	Tous les buffs obtenus disparaissent à la prochaine mort
	 *
	 * 	Buff possibles :
	 *
	 * 			V		Augmentation de la vie de 100%
	 * 			V		Augmentation de la cadence de tir / Augmentation des dégâts
	 * 			V		Augmentation de la vitesse
	 * 			V		Double Jump
	 * 			V		Munitions infinies
	 *
	 *
	 *
	 * */

	public static String[] buffs = {"Jump","Health", "Damage", "Speed", "Munitions"};// "Health", "Damage", "Speed", "Munitions", "Jump"

	private int timer;

	public Buff() {
		super("buff", -150, -150);

		super.largeur = 37;
		super.hauteur = 36;

		super.xi = 42;
		super.yi = 35;

		this.gray = true;
	}

	@Override
	public Image affiche() {

		int nb = 1;

		if(this.hidden) {
			this.timer++;
			if(this.timer > 2200) {
				this.hidden = false;

				Random r = new Random();

				int i = r.nextInt(Main.map.blocs.size()); // On tire un bloc au hasard dans la liste de bloc
				while(Main.map.blocs.get(i).isCeiling()) {i = r.nextInt(Main.map.blocs.size());}
				Coordinate pos = Main.map.blocs.get(i).RandomPos();
				while(Itemthere(pos)) {
					i = r.nextInt(Main.map.blocs.size()); // On retire un bloc au hasard dans la liste de bloc
					while(Main.map.blocs.get(i).isCeiling()) {i = r.nextInt(Main.map.blocs.size());}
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

		}else if(this.gray && !this.hidden) {
			super.compteur ++;
			nb = 1;
			if (super.compteur >= 500) {
				super.compteur = -10;
				this.gray = false;
			}
		}else{
			this.setX(-150);
			this.setY(-150);
		}


		ImageIcon ico;
		Image img;
		ico = new ImageIcon(getClass().getResource("/images/items/"+this.nom+"_"+nb+".png"));
		img = ico.getImage();
		return img;
	}

	@Override
	public void looted(Shooter S) {
		if(!this.isHidden() && !this.gray) {

			if(S.buffs.size()< Buff.buffs.length) {
				Random r = new Random();
				int i = r.nextInt(Buff.buffs.length); // On tire au hasard un buff dans la liste de buffs
				boolean otherB = false;

				for(String b : S.buffs) {
					otherB = otherB || b.equals(Buff.buffs[i]);
				}
				while(otherB) { // Si c'est le même buff
					i = r.nextInt(Buff.buffs.length); // On retire au hasard un buff
					otherB = false;
					for(String b : S.buffs) { // On verifie qu'on ne l'a pas déjà
						otherB = otherB || b.equals(Buff.buffs[i]);
					}
				}

				S.addBuff(Buff.buffs[i]);
				S.getBuffed(Buff.buffs[i]);

				this.gray = true;
				this.hidden = true;
				this.timer = 0;

				Audio.playSound("loot");


			}

		}
	}

}
