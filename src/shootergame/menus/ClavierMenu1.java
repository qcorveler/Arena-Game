package shootergame.menus;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

import shootergame.audio.Audio;
import shootergame.jeu.Main;

public class ClavierMenu1 implements KeyListener{

	@Override
	public void keyReleased(KeyEvent e) {
		if(e.getKeyCode() == KeyEvent.VK_V) {Main.mute();}

		if(e.getKeyCode() == KeyEvent.VK_ENTER) {  // On passe au menu 2
			Main.menu2 = new Menu2();

			Main.menu2.setSize(960, 720);

			Main.Interface = 2;

			Audio.playSound("game_start");


		}
	}

	@Override
	public void keyTyped(KeyEvent e) {}

	@Override
	public void keyPressed(KeyEvent e) {}


}
