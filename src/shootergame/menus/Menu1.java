package shootergame.menus;

import java.awt.Graphics;
import java.awt.Image;

import javax.swing.ImageIcon;
import javax.swing.JPanel;

import shootergame.jeu.Chrono;
import shootergame.jeu.Main;

@SuppressWarnings("serial")
public class Menu1 extends JPanel {

	// Attributs //
	private ImageIcon icoBG;
	private Image imgBG;

	private ImageIcon icoPE; // Icon de la phrase Press Enter
	private Image imgPE;
	private int timer;

	private Thread chronoMenu;

	// Constructeur //
	public Menu1() {
		super();
		this.icoBG = new ImageIcon(getClass().getResource("/images/menus/Menu1.png")); 	// adresse de l'arrière plan (BG)
		this.imgBG = this.icoBG.getImage(); 											// on associe l'image de l'icone à la variable image

		this.icoPE = new ImageIcon(getClass().getResource("/images/menus/Press Enter.png"));
		this.imgPE = this.icoPE.getImage();

		Main.fenetre.setContentPane(this);

		// AJOUT DU KEYLISTENER //
		this.setFocusable(true);
		this.requestFocusInWindow();
		this.addKeyListener(Main.ClavierMenu1);

		// AJOUT DU THREAD // (on relie à la méthode chrono pour la boucle infinie)
		this.chronoMenu = new Thread(new Chrono());
		this.chronoMenu.start();
	}

	// PAINT COMPONENT //
	@Override
	public void paintComponent(Graphics g) {

		super.paintComponent(g);
		Graphics g2 = g;

		g2.drawImage(this.imgBG, 0, 0, null);

		this.timer++;
		if(this.timer<100) {
			g2.drawImage(this.imgPE, 400, 325, null);
		}
		if(this.timer > 150) {
			this.timer=0;
		}
	}
}
