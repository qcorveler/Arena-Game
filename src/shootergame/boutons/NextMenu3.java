package shootergame.boutons;

import java.awt.Image;

import javax.swing.ImageIcon;

import shootergame.audio.Audio;
import shootergame.jeu.Main;
import shootergame.jeu.Player;
import shootergame.jeu.Team;
import shootergame.menus.Menu4;
import shootergame.menus.Skin;
import shootergame.personnages.Shooter;

public class NextMenu3 extends Bouton {

	private boolean notenoughplayers;
	private boolean notenoughteams;

	public NextMenu3() {
		super(750, 600, 160, 50);

		super.DescVisible = false;
		super.isVisible = true;

		this.notenoughplayers = false;
		this.notenoughteams = false;
	}

	@Override
	public void pressed() {
		Audio.playSound("NEXT");
		for(Skin s : Main.menu3.skins) {
			if(!s.NoPlayer()) {
				Player p = new Player(s.getPlayerId());

				p.setShooterName(Skin.names[s.getIndice()]);
				Shooter shooter = new Shooter(p.getShooterName());
				double big = 36*((double)Skin.skinsheight[s.getIndice()]/53 - 1) - 4;
				shooter.setBig((int)big);
				p.setShooter(shooter);
				p.setTeam(Main.teams[s.getTeam()-1]);
				Main.teams[s.getTeam()-1].joueurs.add(p);

				Main.joueurs.add(p);
			}
		}

		// GESTION DU SCORE MAX
		if(Main.gamemode == 1) {Main.SCORE_MAX = Main.joueurs.size()*10 - 10;}
		if(Main.gamemode == 2) {Main.SCORE_MAX = 120;}

		// PAS ASSEZ DE JOUEURS //
		if(Main.joueurs.size()<2) {
			this.notenoughplayers = true;
			Main.menu3.setTip(true);

			Main.joueurs.clear();
			for(Team t : Main.teams) {
				t.joueurs.clear();
			}
		}

		// PAS ASSEZ DE TEAMS //
		else if(NotEnoughTeams()) {
			this.notenoughteams = true;
			Main.menu3.setTip(true);

			Main.joueurs.clear();
			for(Team t : Main.teams) {
				t.joueurs.clear();
			}
		}

		else {
			Main.Interface = 4;
			Main.menu4 = new Menu4();
			Main.menu4.setSize(960, 720);
		}


	}

	@Override
	public Image affiche() {
		ImageIcon ico;
		Image img;
		if(!super.DescVisible) {
			this.x = 750;
			ico = new ImageIcon(getClass().getResource("/images/boutons/next.png"));
			this.notenoughplayers = false;
			this.notenoughteams = false;
			Main.menu3.setTip(false);
			super.imgDesc = null;
		}else {
			this.x = 743;
			ico = new ImageIcon(getClass().getResource("/images/boutons/next2.png"));
		}
		img = ico.getImage();
		return img;
	}

	@Override
	public int getXdesc() {return 150;}

	@Override
	public int getYdesc() {return 510;}

	@Override
	public Image getImgDesc() {
		if(this.notenoughplayers) {
			ImageIcon ico = new ImageIcon(getClass().getResource("/images/menus/notenoughplayer.png"));
			super.imgDesc = ico.getImage();
		}else if(this.notenoughteams) {
			ImageIcon ico = new ImageIcon(getClass().getResource("/images/menus/notenoughteam.png"));
			super.imgDesc = ico.getImage();
		}
		return super.imgDesc;
	}


	public boolean NotEnoughTeams() {

		int nbteams = 0;

		for(Team t : Main.teams) {
			if(t.joueurs.size()>0) {nbteams++;}
		}
		return nbteams<2;
	}

}
