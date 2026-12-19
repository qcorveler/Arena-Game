package shootergame.boutons;

import java.awt.Image;

import javax.swing.ImageIcon;

import shootergame.audio.Audio;
import shootergame.jeu.Main;
import shootergame.menus.Skin;

public class ArrowSkin extends Bouton {

	private boolean right;
	private int position;

	public ArrowSkin(int x, int y, boolean r, int pos) {
		super(x, y, 30, 25);

		super.isVisible = false;

		this.right = r;

		this.position = pos;

	}


	@Override
	public void pressed() {
		Audio.playSound("Switch");
		for(Skin s : Main.menu3.skins) {
			if(s.getPosition()==this.position) {
				if(this.right) {
					s.nextIndice();
				}else {
					s.previousIndice();
				}
			}
		}

	}

	@Override
	public Image affiche() {
		ImageIcon ico;
		String str;
		if(this.right) {
			str = "/images/boutons/arrow_right";
		}else {
			str = "/images/boutons/arrow_left";
		}
		if(this.DescVisible) {
			str = str+1;
		}
		str = str +".png";

		ico = new ImageIcon(getClass().getResource(str));
		return ico.getImage();
	}

	@Override
	public int getXdesc() {return 0;}

	@Override
	public int getYdesc() {return 0;}

}
