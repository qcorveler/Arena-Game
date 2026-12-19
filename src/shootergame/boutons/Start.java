package shootergame.boutons;

import java.awt.Image;

import javax.swing.ImageIcon;

import shootergame.audio.Audio;
import shootergame.bloc.Bloc;
import shootergame.jeu.Main;
import shootergame.jeu.Map1;
import shootergame.jeu.Map2;
import shootergame.jeu.Player;
import shootergame.jeu.Zone;
import shootergame.menus.Stage;

public class Start extends Bouton {

	public Start() {
		super(750, 600, 160, 50);

		super.DescVisible = false;
		super.isVisible = true;
	}

	@Override
	public void pressed() {
		Audio.playSound("game_start");
		// GESTION DU MODE
		Main.Interface = 9;
		if(Main.gamemode == 1) {Main.map = new Map1();}
		else if (Main.gamemode == 2) {Main.map = new Map2();}
		else if (Main.gamemode == 3) {Main.map = new Map1();}
		Main.map.setSize(960, 720);

		// AJOUT DES JOUEURS, GESTION DES SHOOTERS, GESTION DES SKINS, GESTION DES COORDONNÉES DES JOUEURS
		for(Player p : Main.joueurs) {
			Main.map.setShooter(p.getId(), p.getShooter());
		}
		if(Main.map.shooter1 != null) {Main.map.shooter1.spawn();}
		if(Main.map.shooter2 != null) {Main.map.shooter2.spawn();}
		if(Main.map.shooter3 != null) {Main.map.shooter3.spawn();}
		if(Main.map.shooter4 != null) {Main.map.shooter4.spawn();}

		// GESTION DU STAGE, AJOUT DES BLOCS
		Main.map.setImg(Stage.names[Main.menu4.stage.getIndice()]);
		for (Bloc bloc : Stage.blocs) {
			if (bloc.getStage()==Main.menu4.stage.getIndice()) {
				Main.map.blocs.add(bloc);
			}
		}

		// GESTION ET AJOUT DES ZONES
		if(Main.gamemode == 2) {
			for (Zone zone : Stage.zones) {
				if (zone.getStage()==Main.menu4.stage.getIndice()) {
					Main.map.zones.add(zone);
				}
			}
		}

	}

	@Override
	public Image affiche() {
		ImageIcon ico;
		Image img;
		if(!super.DescVisible) {
			this.x = 750;
			ico = new ImageIcon(getClass().getResource("/images/boutons/start.png"));
		}else {
			this.x = 743;
			ico = new ImageIcon(getClass().getResource("/images/boutons/start2.png"));
		}
		img = ico.getImage();
		return img;
	}

	@Override
	public int getXdesc() {return 0;}

	@Override
	public int getYdesc() {return 0;}

}
