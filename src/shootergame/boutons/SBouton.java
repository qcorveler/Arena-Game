package shootergame.boutons;

import java.awt.Image;

import javax.swing.ImageIcon;

import shootergame.audio.Audio;
import shootergame.jeu.Main;
import shootergame.menus.Menu3;

public class SBouton extends Bouton {

	public SBouton() {
		super(640, 300, 120, 120);

		super.icoDesc = new ImageIcon(getClass().getResource("/images/boutons/S_desc.png"));
		super.imgDesc = this.icoDesc.getImage();

		super.DescVisible = false;
		super.isVisible = true;
	}

	@Override
	public void pressed() {
		Audio.playSound("NEXT");
		Main.gamemode = 3;
		Main.Interface = 3;
		Main.menu3 = new Menu3();
		Main.menu3.setSize(960, 720);

	}

	@Override
	public Image affiche() {
		ImageIcon ico;
		Image img;

		ico = new ImageIcon(getClass().getResource("/images/boutons/S_BUTTON.png"));
		img = ico.getImage();
		return img;
	}

	@Override
	public int getXdesc() {return this.getX() - 20;}

	@Override
	public int getYdesc() {return this.getY() + 150;}

}
