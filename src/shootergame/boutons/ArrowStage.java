package shootergame.boutons;

import java.awt.Image;

import javax.swing.ImageIcon;

import shootergame.audio.Audio;
import shootergame.jeu.Main;

public class ArrowStage extends Bouton {

	private boolean right;

	public ArrowStage(int x, int y, boolean r) {
		super(x, y, 250, 317);

		this.right = r;

		this.isVisible = true;
	}

	@Override
	public void pressed() {
		Audio.playSound("Switch");
		if(this.right) {
			Main.menu4.stage.nextIndice();
		}else {
			Main.menu4.stage.previousIndice();
		}

	}

	@Override
	public Image affiche() {
		ImageIcon ico;
		String str;
		if(this.right) {
			str = "/images/boutons/arrowright";
		}else {
			str = "/images/boutons/arrowleft";
		}
		if(this.DescVisible) {
			str = str+1;
		}
		str = str +".png";

		ico = new ImageIcon(getClass().getResource(str));
		return ico.getImage();
	}

	@Override
	public int getXImg() {
		return this.x + 100;
	}

	@Override
	public int getYImg() {
		return this.y + 121;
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
