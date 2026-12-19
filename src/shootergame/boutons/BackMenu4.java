package shootergame.boutons;

import java.awt.Image;

import javax.swing.ImageIcon;

import shootergame.audio.Audio;
import shootergame.jeu.Main;
import shootergame.jeu.Team;

public class BackMenu4 extends Bouton {

	public BackMenu4() {
		super(50, 600, 160, 50);

		super.DescVisible = false;
		super.isVisible = true;
	}

	@Override
	public void pressed() {
		Audio.playSound("BACK");
		Main.joueurs.clear();
		for(Team t : Main.teams) {
			t.joueurs.clear();
		}

		Main.Interface = 3;
		Main.fenetre.setContentPane(Main.menu3);
		Main.menu3.requestFocusInWindow();
		Main.menu3.setXFog(Main.menu4.getXFog1(), Main.menu4.getXFog2());

	}

	@Override
	public Image affiche() {
		ImageIcon ico;
		Image img;
		if(!super.DescVisible) {
			this.x = 50;
			ico = new ImageIcon(getClass().getResource("/images/boutons/back.png"));
		}else {
			this.x = 43;
			ico = new ImageIcon(getClass().getResource("/images/boutons/back2.png"));
		}
		img = ico.getImage();
		return img;
	}

	@Override
	public int getXdesc() {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public int getYdesc() {
		// TODO Auto-generated method stub
		return 0;
	}

}
