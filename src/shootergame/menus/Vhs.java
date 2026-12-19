package shootergame.menus;

import java.awt.Image;

import javax.swing.ImageIcon;

import shootergame.audio.Audio;

public class Vhs {

	private int num;

	private int timervhs;
	private int timerdecompte;

	private int decompte;
	private boolean compte;

	private Image imgDecompte;

	private boolean stop;

	public Vhs(int decompte) {
		this.num = 1;
		this.timervhs = 0;
		this.timerdecompte = 0;
		this.decompte = decompte;
		this.compte = true;

		ImageIcon ico = new ImageIcon(getClass().getResource("/images/vhs/" + this.decompte + ".png"));
		this.imgDecompte = ico.getImage();

		this.stop = false;
	}

	public Vhs() {
		this.num = 1;
		this.timervhs = 0;
		this.timerdecompte = 0;

		this.decompte = 1;
		this.compte = false;

		this.stop = false;
	}

	// GETTERS //

	public int getNum() {return this.num;}
	public int getDecompte() {return this.decompte;}
	public boolean Stop() {return this.stop;}
	public Image getImgDecompte() {return this.imgDecompte;}

	public int getXDecompte() {
		if(this.decompte != 1) {return 420;}
		else {return 450;}
	}
	public int getYDecompte() {return 320;}

	// MÉTHODES //

	public Image affiche(){
		String str = "/images/vhs/vhs";

		this.timervhs++;

		if(this.timervhs > 1) {
			this.timervhs = 0;
			this.timerdecompte ++;
			this.num++;
			if(this.num > 12) {this.num = 1;}
		}
		if(this.timerdecompte > 30 && this.compte) {

			this.timerdecompte = 0;
			this.decompte --;

			Audio.playSound("count");

			if(this.decompte != 0){
				ImageIcon ico = new ImageIcon(getClass().getResource("/images/vhs/" + this.decompte + ".png"));
				this.imgDecompte = ico.getImage();
			}else {
				this.stop = true;
				Audio.playSound("count2");
			}

		}


		str += this.num + ".png";

		ImageIcon ico = new ImageIcon(getClass().getResource(str));

		return ico.getImage();
	}

}
