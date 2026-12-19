package shootergame.menus;

import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.event.MouseMotionListener;

import shootergame.audio.Audio;
import shootergame.boutons.Bouton;
import shootergame.jeu.Coordinate;
import shootergame.jeu.Main;

public class SourisMenuFin implements MouseMotionListener, MouseListener {

	@Override
	public void mouseMoved(MouseEvent e) {
		Coordinate pointer = new Coordinate(e.getPoint());
		for (Bouton b : Main.menufin.boutons) {
			if(b.contient(pointer)) {					// Si la souris est à l'intérieur du bouton
				if(!b.DescIsVisible()) {
					Audio.playSound("hover");
				}
				b.setDescVisible(true);					// On affiche la description
			}else {
				b.setDescVisible(false);				// Sinon on ne l'affiche pas
			}
		}
	}

	@Override
	public void mouseReleased(MouseEvent e) {
		Coordinate pointer = new Coordinate(e.getPoint());
		for(Bouton b : Main.menufin.boutons) {
			if(b.contient(pointer)) {
				b.pressed();
			}
		}
	}

	@Override
	public void mouseClicked(MouseEvent e) {}

	@Override
	public void mousePressed(MouseEvent e) {}
	@Override
	public void mouseEntered(MouseEvent e) {}

	@Override
	public void mouseExited(MouseEvent e) {}

	@Override
	public void mouseDragged(MouseEvent e) {}

}
