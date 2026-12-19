package shootergame.boutons;

import java.awt.Image;

import javax.swing.ImageIcon;

import shootergame.audio.Audio;
import shootergame.jeu.Main;

public class BackMenu3 extends Bouton {

	public BackMenu3() {
		super(50, 600, 160, 50);

		super.DescVisible = false;
		super.isVisible = true;
	}

	@Override
	public void pressed() {
		Audio.playSound("BACK");
		Main.Interface = 2;
		Main.fenetre.setContentPane(Main.menu2);
		Main.menu2.requestFocusInWindow();
		Main.menu2.setXFog(Main.menu3.getXFog1(), Main.menu3.getXFog2());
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
	public int getXdesc() {return 0;}

	@Override
	public int getYdesc() {return 0;}

}
