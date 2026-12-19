package shootergame.menus;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.event.MouseListener;
import java.awt.event.MouseMotionListener;
import java.util.ArrayList;

import javax.swing.ImageIcon;
import javax.swing.JPanel;

import shootergame.boutons.Bouton;
import shootergame.boutons.BoutonMenuFin;
import shootergame.jeu.Chrono;
import shootergame.jeu.Main;
import shootergame.jeu.Player;

@SuppressWarnings("serial")
public class MenuFin extends JPanel{
	// Attributs //
		private ImageIcon icoBG;
		private Image imgBG;

		private Thread chronoMenu;

		private ImageIcon icoFog1;					// Variables pour faire bouger le fog sur l'image
		private Image imgFog1;						// SI on veut du fog, décommenter ces lignes ainsi que l.51 - 56 et partie à la fin
		private int xFog1;							// Le jeu devient effroyablement lent si on met du brouillard (probablement trop de pixels à afficher ://
		private int xFog2;							// En plus le fog est trop violent je sais pas comment le rendre moins véner

		private ImageIcon icoScore;					// Score
		private Image imgScore;

		public ArrayList<Bouton> boutons;

		public ArrayList<Skin> skins;

		public Image clock;
		public int Time;


		// CONSTRUCTEUR //

		public MenuFin() {
			super();
			this.icoBG = new ImageIcon(getClass().getResource("/images/menus/backdrop3.png")); 		// adresse de l'arrière plan (BG)
			this.imgBG = this.icoBG.getImage(); 												// on associe l'image de l'icone à la variable image

			this.icoFog1 = new ImageIcon(getClass().getResource("/images/particles/fog.png"));
			this.imgFog1 = this.icoFog1.getImage();
			this.xFog1 = Main.menu3.getXFog1();
			this.xFog2 = Main.menu3.getXFog2();

			this.icoScore = new ImageIcon(getClass().getResource("/images/menus/score.png"));
			this.imgScore = this.icoScore.getImage();

			ImageIcon icoclock = new ImageIcon(getClass().getResource("/images/score/Time.png"));
			this.clock = icoclock.getImage();

			this.Time = Main.map.getTimer().getSecondesPassees();


			// Instanciation de la liste de skins //

			this.skins = new ArrayList<>();

			for(Player p : Main.joueurs) {
				Skin s = new Skin(0, 400, p.getShooterName(), p.getId());
				s.setWinner(p.Win());
				this.skins.add(s);
			}



			// Instanciation de la liste de boutons //

			this.boutons = new ArrayList<>();
			this.boutons.add(new BoutonMenuFin());

			Main.fenetre.setContentPane(this);
			this.requestFocusInWindow();

			// AJOUT DU MOUSE LISTENER //
			MouseListener mouse = Main.SourisMenuFin;
			this.addMouseListener(mouse);
			this.addMouseMotionListener((MouseMotionListener) mouse);

			// AJOUT DU THREAD // (on relie à la méthode chrono pour la boucle infinie)
			this.chronoMenu = new Thread(new Chrono());
			this.chronoMenu.start();

		}

		public int getXFog1() {return this.xFog1;}
		public int getXFog2() {return this.xFog2;}

		private void afficheEncadre(Graphics2D g) {

			int nbp = Main.joueurs.size();

			int x1 = 960/2 - (180*nbp)/2 + 20;

			int compteurplayer = 0;

			ImageIcon ico;

			for(Player p : Main.joueurs) {
				ico = new ImageIcon(getClass().getResource("/images/menus/team" + p.getTeam().getNumero() + ".png"));
				g.drawImage(ico.getImage(), x1 + compteurplayer*180, 250, null);

				g.drawImage(this.skins.get(compteurplayer).afficheSkin(), x1 + compteurplayer*180 + 30, this.skins.get(compteurplayer).getY(), null);

				g.setColor(Color.white);
				g.setFont(new Font("Arial", Font.BOLD, 25));
				g.drawString(p.getScore()+" ", x1 + compteurplayer*180 + 70, 460);

				compteurplayer ++;
			}
		}

		// PAINT COMPONENT //
		@Override
		public void paintComponent(Graphics g) {
			super.paintComponent(g);
			Graphics2D g2 = (Graphics2D)g;

			g2.drawImage(this.imgBG, 0, 0, null);

			// Affichage fog
			this.xFog1 ++; this.xFog2++;
			g2.drawImage(this.imgFog1, this.xFog1, 0, null);
			g2.drawImage(this.imgFog1, this.xFog2, 0, null);
			if(this.xFog1 == 960) {
				this.xFog1 = 0;
				this.xFog2 = -960;
			}

			g2.drawImage(this.imgScore, 430, 530, null);

			g2.setColor(Color.white);
			g2.setFont(new Font("Arial", Font.BOLD, 25));
			g2.drawString(this.Time/60 + " : ", 460, 110);
			if(this.Time%60 < 10) {g2.drawString("0" + this.Time%60 +"", 495, 110);}
			else {g2.drawString(this.Time%60 +"", 495, 110);}
			g2.drawImage(this.clock, 420, 88, null);

			this.afficheEncadre(g2);

			ImageIcon winner;
			for(Player p : Main.joueurs) {
				if(p.Win()) {
					winner = new ImageIcon(getClass().getResource("/images/score/t_"+p.getTeam().getNumero() + ".png"));
					g2.drawImage(winner.getImage(), 400, 150, null);
					break;
				}
			}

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
