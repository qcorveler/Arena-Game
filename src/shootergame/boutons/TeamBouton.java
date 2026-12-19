package shootergame.boutons;

import java.awt.Image;

import javax.swing.ImageIcon;

import shootergame.audio.Audio;
import shootergame.jeu.Main;

public class TeamBouton extends Bouton {

	private int team;
	private int position; // Position du bouton (l'entier correspond au numéro de l'encadrement de menu3

	public TeamBouton(int x, int y, int team, int pos) {
		super(x, y, 80, 20);

		if(team<5&&team>0) { // Il ne peut y avoir que 4 teams
			this.team = team;
		}else {this.team = 1;}

		if(pos<5&&pos>0) { // Et donc 4 positions
			this.position = pos;
		}else {this.position = 1;}

		super.isVisible = true;
		super.DescVisible = false;
		super.icoDesc = null;
		super.imgDesc = null;
	}

	public int getPosition() {return this.position;}
	public int getTeam() {return this.team;}

	public void ChangeEncadrement() {
		ImageIcon ico = new ImageIcon(getClass().getResource("/images/menus/team" + this.team + ".png"));
		Image img = ico.getImage();

		if(this.position == 1) {Main.menu3.setImgE1(img);}
		if(this.position == 2) {Main.menu3.setImgE2(img);}
		if(this.position == 3) {Main.menu3.setImgE3(img);}
		if(this.position == 4) {Main.menu3.setImgE4(img);}
	}

	@Override
	public void pressed() {
		Audio.playSound("Switch");
		if(this.isVisible) {
			this.team ++;
			if(this.team > 4) {
				this.team = 1;
			}
			ChangeEncadrement();
		}
	}

	@Override
	public Image affiche() {
		ImageIcon ico;

		if(!super.DescVisible) {
			ico = new ImageIcon(getClass().getResource("/images/boutons/Team"+ this.team + "1.png"));
		}else {
			ico = new ImageIcon(getClass().getResource("/images/boutons/Team"+ this.team + "2.png"));
		}

		return ico.getImage();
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
