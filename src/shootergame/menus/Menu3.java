package shootergame.menus;

import java.awt.Graphics;
import java.awt.Image;
import java.awt.event.MouseListener;
import java.awt.event.MouseMotionListener;
import java.util.ArrayList;

import javax.swing.ImageIcon;
import javax.swing.JPanel;

import shootergame.boutons.BackMenu3;
import shootergame.boutons.Bouton;
import shootergame.boutons.NextMenu3;
import shootergame.jeu.Chrono;
import shootergame.jeu.Main;

@SuppressWarnings("serial")
public class Menu3 extends JPanel{

	// Attributs //
	private ImageIcon icoBG;
	private Image imgBG;

	private Thread chronoMenu;

	private ImageIcon icoFog1;					// Variables pour faire bouger le fog sur l'image
	private Image imgFog1;						// SI on veut du fog, décommenter ces lignes ainsi que l.51 - 56 et partie à la fin
	private int xFog1;							// Le jeu devient effroyablement lent si on met du brouillard (probablement trop de pixels à afficher ://
	private int xFog2;							// En plus le fog est trop violent je sais pas comment le rendre moins véner

	private ImageIcon icoCP;	// Customize Players
	private Image imgCP;

	private ImageIcon icoE1; 	// Encadré 1 pour le P1
	private Image imgE1;
	private ImageIcon icoE2;	// Encadré 2 pour le P2
	private Image imgE2;
	private ImageIcon icoE3;	// Encadré 3 pour le P3
	private Image imgE3;
	private ImageIcon icoE4; 	// Encadré 4 pour le P4
	private Image imgE4;

	private boolean tip;
	private ImageIcon icoTip;
	private Image imgTip;

	public ArrayList<Bouton> boutons;
	public ArrayList<Skin> skins;

	// CONSTRUCTEUR //

	public Menu3() {
		super();
		this.icoBG = new ImageIcon(getClass().getResource("/images/menus/backdrop3.png")); 		// adresse de l'arrière plan (BG)
		this.imgBG = this.icoBG.getImage(); 												// on associe l'image de l'icone à la variable image

		this.icoFog1 = new ImageIcon(getClass().getResource("/images/particles/fog.png"));
		this.imgFog1 = this.icoFog1.getImage();
		this.xFog1 = Main.menu2.getXFog1();
		this.xFog2 = Main.menu2.getXFog2();

		this.icoCP = new ImageIcon(getClass().getResource("/images/menus/customize_players.png"));
		this.imgCP = this.icoCP.getImage();

		this.icoE1 = new ImageIcon(getClass().getResource("/images/menus/team1.png"));
		this.imgE1 = this.icoE1.getImage();
		this.icoE2 = new ImageIcon(getClass().getResource("/images/menus/team2.png"));
		this.imgE2 = this.icoE2.getImage();
		this.icoE3 = new ImageIcon(getClass().getResource("/images/menus/team3.png"));
		this.imgE3 = this.icoE3.getImage();
		this.icoE4 = new ImageIcon(getClass().getResource("/images/menus/team4.png"));
		this.imgE4 = this.icoE4.getImage();

		this.icoTip = new ImageIcon(getClass().getResource("/images/menus/TIPS.png"));
		this.imgTip = this.icoTip.getImage();

		// Instanciation de la liste de skins //

		this.skins = new ArrayList<>();

		this.skins.add(new Skin(165, 360, 1, 1));
		this.skins.add(new Skin(345, 360, 0, 2));
		this.skins.add(new Skin(525, 360, 0, 3));
		this.skins.add(new Skin(705, 360, 0, 4));

		// Instanciation de la liste de boutons //

		this.boutons = new ArrayList<>();

		this.boutons.add(new BackMenu3());
		this.boutons.add(new NextMenu3());

		this.boutons.add(this.skins.get(0).getTeamBouton());
		this.boutons.add(this.skins.get(1).getTeamBouton());
		this.boutons.add(this.skins.get(2).getTeamBouton());
		this.boutons.add(this.skins.get(3).getTeamBouton());

		this.boutons.add(this.skins.get(0).getArrowLeft());
		this.boutons.add(this.skins.get(0).getArrowRight());
		this.boutons.add(this.skins.get(1).getArrowLeft());
		this.boutons.add(this.skins.get(1).getArrowRight());
		this.boutons.add(this.skins.get(2).getArrowLeft());
		this.boutons.add(this.skins.get(2).getArrowRight());
		this.boutons.add(this.skins.get(3).getArrowLeft());
		this.boutons.add(this.skins.get(3).getArrowRight());

		Main.fenetre.setContentPane(this);
		this.requestFocusInWindow();

		// AJOUT DU MOUSE LISTENER //
		MouseListener mouse = Main.SourisMenu3;
		this.addMouseListener(mouse);
		this.addMouseMotionListener((MouseMotionListener) mouse);

		// AJOUT DU THREAD // (on relie à la méthode chrono pour la boucle infinie)
		this.chronoMenu = new Thread(new Chrono());
		this.chronoMenu.start();
	}

	// MÉTHODES //
	public int getXFog1() {return this.xFog1;}
	public int getXFog2() {return this.xFog2;}
	public boolean isTip() {return this.tip;}

	public void setXFog(int x1, int x2) {this.xFog1 = x1; this.xFog2 = x2;}

	public void setImgE1(Image img) {this.imgE1 = img;}
	public void setImgE2(Image img) {this.imgE2 = img;}
	public void setImgE3(Image img) {this.imgE3 = img;}
	public void setImgE4(Image img) {this.imgE4 = img;}
	public void setTip(boolean b) {this.tip = b;}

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

		g2.drawImage(this.imgCP, 240, 100, null);

		int x = 135; int y = 250;
		g2.drawImage(this.imgE1, x+0*180, y, null);
		g2.drawImage(this.imgE2, x+1*180, y, null);
		g2.drawImage(this.imgE3, x+2*180, y, null);
		g2.drawImage(this.imgE4, x+3*180, y, null);

		for(Skin s : this.skins) {
			g2.drawImage(s.afficheSkin(), s.getX(), s.getY(), null);
			g2.drawImage(s.afficheName(), s.getXName(), s.getYName(), null);
			if(!s.NoPlayer()) {
				g2.drawImage(s.afficheP(), s.getXP(), s.getYP(), null);
			}
		}

		if(this.tip) {
			g2.drawImage(this.imgTip, 100, 500, null);
		}

		for(Bouton b : this.boutons) {

			if(b.isVisible()) {
				g2.drawImage(b.affiche(), b.getX(), b.getY(), null);

				if(b.DescIsVisible()) {
					g2.drawImage(b.getImgDesc(), b.getXdesc(), b.getYdesc(), null);

				}

			}
		}


	}

//	public void StartThread() {
//		this.chronoMenu.start();
//	}

	public void CloseThread() {
//		this.chronoMenu.stop();
	}
}
