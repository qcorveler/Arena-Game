package shootergame.menus;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Image;
import java.awt.event.MouseListener;
import java.awt.event.MouseMotionListener;
import java.util.ArrayList;

import javax.swing.ImageIcon;
import javax.swing.JPanel;

import shootergame.boutons.ArrowStage;
import shootergame.boutons.BackMenu4;
import shootergame.boutons.Bouton;
import shootergame.boutons.Start;
import shootergame.jeu.Chrono;
import shootergame.jeu.Main;

@SuppressWarnings("serial")
public class Menu4 extends JPanel{
	// Attributs //
	private ImageIcon icoBG;
	private Image imgBG;

	private Thread chronoMenu;

	private ImageIcon icoFog1;					// Variables pour faire bouger le fog sur l'image
	private Image imgFog1;						// SI on veut du fog, décommenter ces lignes ainsi que l.51 - 56 et partie à la fin
	private int xFog1;							// Le jeu devient effroyablement lent si on met du brouillard (probablement trop de pixels à afficher ://
	private int xFog2;							// En plus le fog est trop violent je sais pas comment le rendre moins véner

	private ImageIcon icoCM;	// Choose Map
	private Image imgCM;

	public ArrayList<Bouton> boutons;

	public Stage stage;

	// CONSTRUCTEUR //

	public Menu4() {
		super();
		this.icoBG = new ImageIcon(getClass().getResource("/images/menus/backdrop3.png")); 		// adresse de l'arrière plan (BG)
		this.imgBG = this.icoBG.getImage(); 												// on associe l'image de l'icone à la variable image

		this.icoFog1 = new ImageIcon(getClass().getResource("/images/particles/fog.png"));
		this.imgFog1 = this.icoFog1.getImage();
		this.xFog1 = Main.menu3.getXFog1();
		this.xFog2 = Main.menu3.getXFog2();

		this.icoCM = new ImageIcon(getClass().getResource("/images/menus/choose_map.png"));
		this.imgCM = this.icoCM.getImage();

		this.stage = new Stage(268, 190, 0);

		// Instanciation de la liste de boutons //

		this.boutons = new ArrayList<>();

		this.boutons.add(new BackMenu4());
		this.boutons.add(new Start());
		this.boutons.add(new ArrowStage(100, 190, false));
		this.boutons.add(new ArrowStage(610, 190, true));

		Main.fenetre.setContentPane(this);
		this.requestFocusInWindow();

		// AJOUT DU MOUSE LISTENER //
		MouseListener mouse = Main.SourisMenu4;
		this.addMouseListener(mouse);
		this.addMouseMotionListener((MouseMotionListener) mouse);

		// AJOUT DU THREAD // (on relie à la méthode chrono pour la boucle infinie)
		this.chronoMenu = new Thread(new Chrono());
		this.chronoMenu.start();

	}

	public int getXFog1() {return this.xFog1;}
	public int getXFog2() {return this.xFog2;}

	// PAINT COMPONANT //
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

		g2.drawImage(this.imgCM, 336, 100, null);

		// AFFICHAGE DU STAGE //
		g2.setColor(Color.WHITE);
		g2.fillRect(this.stage.getX() - 5, this.stage.getY() - 5, 433, 327);
		g2.drawImage(this.stage.afficheBG(), this.stage.getX(), this.stage.getY(), null);
		g2.drawImage(this.stage.afficheFG(), this.stage.getX(), this.stage.getY(), null);
		g2.drawImage(this.stage.afficheName(), this.stage.getXName(), this.stage.getYName(), null);

		for(Bouton b : this.boutons) {

			if(b.isVisible()) {
				g2.drawImage(b.affiche(), b.getXImg(), b.getYImg(), null);

				if(b.DescIsVisible()) {
					g2.drawImage(b.getImgDesc(), b.getXdesc(), b.getYdesc(), null);
				}

			}
		}
	}
}
