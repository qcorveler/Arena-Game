package shootergame.boutons;

import java.awt.Image;

import javax.swing.ImageIcon;

import shootergame.audio.Audio;
import shootergame.jeu.Main;
import shootergame.jeu.Team;
import shootergame.menus.Menu1;

public class BoutonMenuFin extends Bouton {

	public BoutonMenuFin() {
		super(400, 580, 165, 50);
		this.isVisible = true;
	}

	@Override
	public void pressed() {
		Audio.playSound("NEXT");

		// RESET
		Main.joueurs.clear();
		for(Team t : Main.teams) {
			t.reset();
		}

		// Retour sur le menu 1
		Main.Interface = 1;
		Main.menu1 = new Menu1();
		Main.menu1.setSize(960, 720);
	}

	@Override
	public Image affiche() {
		ImageIcon ico;
		Image img;
		if(!super.DescVisible) {
			this.x = 400;
			ico = new ImageIcon(getClass().getResource("/images/boutons/menu.png"));
		}else {
			this.x = 393;
			ico = new ImageIcon(getClass().getResource("/images/boutons/menu2.png"));
		}
		img = ico.getImage();
		return img;
	}

	@Override
	public int getXdesc() {return 0;}

	@Override
	public int getYdesc() {return 0;}

}
