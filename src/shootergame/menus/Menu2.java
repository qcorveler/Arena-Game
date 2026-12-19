package shootergame.menus;

import java.awt.Graphics;
import java.awt.Image;
import java.awt.event.MouseListener;
import java.awt.event.MouseMotionListener;
import java.util.ArrayList;

import javax.swing.ImageIcon;
import javax.swing.JPanel;

import shootergame.boutons.Bouton;
import shootergame.boutons.DMBouton;
import shootergame.boutons.SBouton;
import shootergame.boutons.ZDBouton;
import shootergame.jeu.Chrono;
import shootergame.jeu.Main;

@SuppressWarnings("serial")
public class Menu2 extends JPanel {

	// Attributs //
	private ImageIcon icoBG;
	private Image imgBG;

	private Thread chronoMenu;

	private ImageIcon icoFog1;					// Variables pour faire bouger le fog sur l'image
	private Image imgFog1;						// SI on veut du fog, décommenter ces lignes ainsi que l.51 - 56 et partie à la fin
	private int xFog1;							// Le jeu devient effroyablement lent si on met du brouillard (probablement trop de pixels à afficher ://
	private int xFog2;							// En plus le fog est trop violent je sais pas comment le rendre moins véner

	private ImageIcon icoCM;	// choose gamemode
	private Image imgCM;

	public ArrayList<Bouton> boutons;

	// Constructeur //
	public Menu2() {
		super();
		this.icoBG = new ImageIcon(getClass().getResource("/images/menus/backdrop3.png")); 		// adresse de l'arrière plan (BG)
		this.imgBG = this.icoBG.getImage(); 												// on associe l'image de l'icone à la variable image

		this.icoFog1 = new ImageIcon(getClass().getResource("/images/particles/fog.png"));
		this.imgFog1 = this.icoFog1.getImage();
		this.xFog1 = 0;
		this.xFog2 = -960;

		this.icoCM = new ImageIcon(getClass().getResource("/images/menus/choose_mode.png"));
		this.imgCM = this.icoCM.getImage();

		// Instanciation de la liste de boutons //

		this.boutons = new ArrayList<>();

		this.boutons.add(new DMBouton());
		this.boutons.add(new ZDBouton());
		this.boutons.add(new SBouton());

		Main.fenetre.setContentPane(this);
		this.requestFocusInWindow();

		// AJOUT DU MOUSE LISTENER //
		MouseListener mouse = Main.SourisMenu2;
		this.addMouseListener(mouse);
		this.addMouseMotionListener((MouseMotionListener) mouse);

		// AJOUT DU THREAD // (on relie à la méthode chrono pour la boucle infinie)
		this.chronoMenu = new Thread(new Chrono());
		this.chronoMenu.start();
	}

	// MÉTHODES //

	public int getXFog1() {return this.xFog1;}
	public int getXFog2() {return this.xFog2;}
	public void setXFog(int x1, int x2) {this.xFog1 = x1; this.xFog2 = x2;}

	// PAINT COMPONENT //
	@Override
	public void paintComponent(Graphics g) {

		super.paintComponent(g);
		Graphics g2 = g;

		g2.drawImage(this.imgBG, 0, 0, null);

		// Affichage fog
		this.xFog1 ++; this.xFog2++;
		g2.drawImage(this.imgFog1, this.xFog1, 0, null);
		g2.drawImage(this.imgFog1, this.xFog2, 0, null);
		if(this.xFog1 == 960) {
			this.xFog1 = 0;
			this.xFog2 = -960;
		}

		g2.drawImage(this.imgCM, 270, 100, null);

		for(Bouton b : this.boutons) {
			g2.drawImage(b.affiche(), b.getX(), b.getY(), null);

			if(b.DescIsVisible()) {
				g2.drawImage(b.getImgDesc(), b.getXdesc(), b.getYdesc(), null);
			}
		}
	}
}
