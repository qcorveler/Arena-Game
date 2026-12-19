package shootergame.jeu;

import java.awt.AlphaComposite;
import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Image;

import javax.swing.ImageIcon;

import shootergame.audio.Audio;
import shootergame.balles.Balle;
import shootergame.bloc.Bloc;
import shootergame.items.Buff;
import shootergame.items.Chest;
import shootergame.items.HealPack;
import shootergame.items.Item;
import shootergame.menus.MenuFin;
import shootergame.particules.Particule;

@SuppressWarnings("serial")
public class Map1 extends Map {


//	private ImageIcon icoFog1;					// Variables pour faire bouger le fog sur l'image
//	private ImageIcon icoFog2;
//	private Image imgFog1;						// SI on veut du fog, décommenter ces lignes ainsi que l.51 - 56 et partie à la fin
//	private Image imgFog2;						// Le jeu devient effroyablement lent si on met du brouillard (probablement trop de pixels à afficher ://
//	private int xFog1;							// En plus le fog est trop violent je sais pas comment le rendre moins véner
//	private int xFog2;

	private final Color GRIS = new Color(50,50,50);
	private final Color VERT = new Color(25, 150, 0);
	private final Color ROUGE = new Color(225, 10, 10);

	private Score score;
	private final Font fontscore = new Font("Arial", Font.BOLD, 25);

	private Image clock;

	private boolean soundGO;


	// CONSTRUCTEUR //
	public Map1() {

		super();

//		this.icoFog1 = new ImageIcon(getClass().getResource("/images/particles/fog.png"));
//		this.imgFog1 = this.icoFog1.getImage();
//		this.icoFog2 = new ImageIcon(getClass().getResource("/images/particles/fog.png"));
//		this.imgFog2 = this.icoFog1.getImage();
//		this.xFog1 = 0;
//		this.xFog2 = -960;

		for(int i = 0; i < 4 ; i++) {this.items.add(new Chest());} // Ajout de 4 coffres dans la liste d'items
		this.items.add(new HealPack());
		this.items.add(new Buff());



		this.score = new Score();
		this.timer = new Timer();
		ImageIcon icoclock = new ImageIcon(getClass().getResource("/images/score/Time.png"));
		this.clock = icoclock.getImage();

		this.soundGO = false;
	}

	// SETTERS //

	// GETTERS //

	// MÉTHODES //

	@Override
	public void paintComponent(Graphics g) { // On programme ici tout ce qu'on veut afficher
			super.paintComponent(g);
			Graphics2D g2 = (Graphics2D)g;

			if(this.shooter1 != null) {this.shooter1.setDx(this.shooter1.getDxTamp());} //Ceci sert à récupérer dans le dx la valeur correspondant au bon déplacement (vers la gauche ou vers la droite)
			if(this.shooter2 != null) {this.shooter2.setDx(this.shooter2.getDxTamp());}
			if(this.shooter3 != null) {this.shooter3.setDx(this.shooter3.getDxTamp());}
			if(this.shooter4 != null) {this.shooter4.setDx(this.shooter4.getDxTamp());}

			// Détection de collision //
			// La détection de collision a pour but de modifier la valeur de dx si elle doit l'être
			boolean blocproche1 = false; // Le shooter1 est il proche d'un bloc ?
			boolean blocproche2 = false;
			boolean blocproche3 = false;
			boolean blocproche4 = false;
			for (Bloc bloc : this.blocs) {

				if(this.shooter1 != null) {if(this.shooter1.proche(bloc)) {this.shooter1.contact(bloc); blocproche1 = true;}} // detection pour le shooter1
				if(this.shooter2 != null) {if(this.shooter2.proche(bloc)) {this.shooter2.contact(bloc); blocproche2 = true;}}
				if(this.shooter3 != null) {if(this.shooter3.proche(bloc)) {this.shooter3.contact(bloc); blocproche3 = true;}}
				if(this.shooter4 != null) {if(this.shooter4.proche(bloc)) {this.shooter4.contact(bloc); blocproche4 = true;}}

				for (Balle balle : this.balles) { // détection pour les balles
					if(balle.proche(bloc)) {balle.contact(bloc);}
				}
				balles.removeAll(this.removeballes); // On retire les balles qui ont rencontré des blocs
				this.removeballes.clear();
			}
			if(this.shooter1 != null) {if (!blocproche1) {this.shooter1.setySol(750);}} // si aucun bloc n'est proche, le sol est fixé au minimum
			if(this.shooter2 != null) {if (!blocproche2) {this.shooter2.setySol(750);}}
			if(this.shooter3 != null) {if (!blocproche3) {this.shooter3.setySol(750);}}
			if(this.shooter4 != null) {if (!blocproche4) {this.shooter4.setySol(750);}}

			if(this.shooter1 != null && !this.shooter1.isMort()) {this.shooter1.deplacementShooter();} // On fait déplacer le shooter si dx != 0
			if(this.shooter2 != null && !this.shooter2.isMort()) {this.shooter2.deplacementShooter();}
			if(this.shooter3 != null && !this.shooter3.isMort()) {this.shooter3.deplacementShooter();} // On fait déplacer le shooter si dx != 0
			if(this.shooter4 != null && !this.shooter4.isMort()) {this.shooter4.deplacementShooter();}

			// AFFICHAGE DE LA MAP
			g2.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 1f));
			g2.drawImage(this.imgBG, 0, 0, null); // On affiche le BG

			// Affichage des particules
			for (Particule p : this.particules) {
				g2.drawImage(p.affiche(), p.getX(), p.getY(), null);
			}
			this.particules.removeAll(this.removeparticules);
			this.removeparticules.clear();

			// Affichage des barres de vie et de munitions

			float pv1 = 0;
			float pv2 = 0;
			float pv3 = 0;
			float pv4 = 0;

			if(this.shooter1 != null && !this.shooter1.isMort()) {pv1 = ((float)this.shooter1.getPV()/(float)this.shooter1.getPV_MAX())*45;} 			// Récupération des pv du shooter1
			if(this.shooter2 != null && !this.shooter2.isMort()) {pv2 = ((float)this.shooter2.getPV()/(float)this.shooter2.getPV_MAX())*45;}
			if(this.shooter3 != null && !this.shooter3.isMort()) {pv3 = ((float)this.shooter3.getPV()/(float)this.shooter3.getPV_MAX())*45;}
			if(this.shooter4 != null && !this.shooter4.isMort()) {pv4 = ((float)this.shooter4.getPV()/(float)this.shooter4.getPV_MAX())*45;}

			g2.setColor(this.GRIS);   		 														// GRIS FONCÉ

			if(this.shooter1 != null && !this.shooter1.isMort()) {g2.fillRoundRect(this.shooter1.getxHB() - 1, this.shooter1.getyHB() - 1, 47, 12, 5, 5);} // Contour de la barre de vie
			if(this.shooter2 != null && !this.shooter2.isMort()) {g2.fillRoundRect(this.shooter2.getxHB() - 1, this.shooter2.getyHB() - 1, 47, 12, 5, 5);}
			if(this.shooter3 != null && !this.shooter3.isMort()) {g2.fillRoundRect(this.shooter3.getxHB() - 1, this.shooter3.getyHB() - 1, 47, 12, 5, 5);}
			if(this.shooter4 != null && !this.shooter4.isMort()) {g2.fillRoundRect(this.shooter4.getxHB() - 1, this.shooter4.getyHB() - 1, 47, 12, 5, 5);}

			g2.setColor(this.ROUGE);			 													// ROUGE des PV perdus

			if(this.shooter1 != null && !this.shooter1.isMort()) {g2.fillRoundRect(this.shooter1.getxHB(), this.shooter1.getyHB(), 45, 10, 5, 5);} 		// Barre de vie shooter1
			if(this.shooter2 != null && !this.shooter2.isMort()) {g2.fillRoundRect(this.shooter2.getxHB(), this.shooter2.getyHB(), 45, 10, 5, 5);}
			if(this.shooter3 != null && !this.shooter3.isMort()) {g2.fillRoundRect(this.shooter3.getxHB(), this.shooter3.getyHB(), 45, 10, 5, 5);}
			if(this.shooter4 != null && !this.shooter4.isMort()) {g2.fillRoundRect(this.shooter4.getxHB(), this.shooter4.getyHB(), 45, 10, 5, 5);}

			g2.setColor(Color.white);																// BLANC des dégâts

			for(Player p : Main.joueurs) {
				if(!p.getShooter().isMort()) {g2.fillRoundRect(p.getShooter().getxHB(), p.getShooter().getyHB(),(int)(((float)p.getShooter().getPV_blanc()/(float)p.getShooter().getPV_MAX())*45), 10, 5, 5);}
			}

			g2.setColor(this.VERT);																	// VERT de la barre de vie

			if(this.shooter1 != null && !this.shooter1.isMort()) {g2.fillRoundRect(this.shooter1.getxHB(), this.shooter1.getyHB(), (int)pv1, 10, 5, 5);} 	// PV du shooter1
			if(this.shooter2 != null && !this.shooter2.isMort()) {g2.fillRoundRect(this.shooter2.getxHB(), this.shooter2.getyHB(), (int)pv2, 10, 5, 5);}
			if(this.shooter3 != null && !this.shooter3.isMort()) {g2.fillRoundRect(this.shooter3.getxHB(), this.shooter3.getyHB(), (int)pv3, 10, 5, 5);}
			if(this.shooter4 != null && !this.shooter4.isMort()) {g2.fillRoundRect(this.shooter4.getxHB(), this.shooter4.getyHB(), (int)pv4, 10, 5, 5);}

			if(this.shooter1 != null && !this.shooter1.isMort()) {if(!this.shooter1.getArme().getNom().equals("Pistol") && !this.shooter1.hasInfiniteMunitions()) {
				float munitions = ((float) this.shooter1.getArme().getMunitions()/(float) this.shooter1.getArme().getMunitions_MAX())*35;	// Récupération des munitions du shooter1
				g2.setColor(this.GRIS);																							// GRIS FONCÉ des munitions perdues
				g2.fillRoundRect(this.shooter1.getxMB() -1, this.shooter1.getyMB() -1, 37, 7, 2, 2);										// Barre de Munitions
				g2.setColor(Color.orange);																									// ORANGE de la barre de munitions
				g2.fillRoundRect(this.shooter1.getxMB(), this.shooter1.getyMB(), (int)munitions, 5, 2, 2);									// Munitions du shooter1
			}}
			if(this.shooter2 != null && !this.shooter2.isMort()) {if(!this.shooter2.getArme().getNom().equals("Pistol") && !this.shooter2.hasInfiniteMunitions()) {
				float munitions = ((float) this.shooter2.getArme().getMunitions()/(float) this.shooter2.getArme().getMunitions_MAX())*35;	// Récupération des munitions du shooter1
				g2.setColor(this.GRIS);																							// GRIS FONCÉ des munitions perdues
				g2.fillRoundRect(this.shooter2.getxMB() -1, this.shooter2.getyMB() -1, 37, 7, 2, 2);										// Barre de Munitions
				g2.setColor(Color.orange);																									// ORANGE de la barre de munitions
				g2.fillRoundRect(this.shooter2.getxMB(), this.shooter2.getyMB(), (int)munitions, 5, 2, 2);									// Munitions du shooter1
			}}
			if(this.shooter3 != null && !this.shooter3.isMort()) {if(!this.shooter3.getArme().getNom().equals("Pistol") && !this.shooter3.hasInfiniteMunitions()) {
				float munitions = ((float) this.shooter3.getArme().getMunitions()/(float) this.shooter3.getArme().getMunitions_MAX())*35;	// Récupération des munitions du shooter1
				g2.setColor(this.GRIS);																							// GRIS FONCÉ des munitions perdues
				g2.fillRoundRect(this.shooter3.getxMB() -1, this.shooter3.getyMB() -1, 37, 7, 2, 2);										// Barre de Munitions
				g2.setColor(Color.orange);																									// ORANGE de la barre de munitions
				g2.fillRoundRect(this.shooter3.getxMB(), this.shooter3.getyMB(), (int)munitions, 5, 2, 2);									// Munitions du shooter1
			}}
			if(this.shooter4 != null && !this.shooter4.isMort()) {if(!this.shooter4.getArme().getNom().equals("Pistol") && !this.shooter4.hasInfiniteMunitions()) {
				float munitions = ((float) this.shooter4.getArme().getMunitions()/(float) this.shooter4.getArme().getMunitions_MAX())*35;	// Récupération des munitions du shooter1
				g2.setColor(this.GRIS);																							// GRIS FONCÉ des munitions perdues
				g2.fillRoundRect(this.shooter4.getxMB() -1, this.shooter4.getyMB() -1, 37, 7, 2, 2);										// Barre de Munitions
				g2.setColor(Color.orange);																									// ORANGE de la barre de munitions
				g2.fillRoundRect(this.shooter4.getxMB(), this.shooter4.getyMB(), (int)munitions, 5, 2, 2);									// Munitions du shooter1
			}}

			// Affichage des items
			// Gestion des contacts avec les items
			for (Item i : this.items) {

				if(i.isGray()) {g2.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 0.5f));}
				else{g2.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 1f));}
				g2.drawImage(i.affiche(), i.getX(), i.getY(), null);

				this.shooter1.contact(i);
				this.shooter2.contact(i);
				if(this.shooter3 != null) {this.shooter3.contact(i);}
				if(this.shooter4 != null) {this.shooter4.contact(i);}
			}
			this.items.removeAll(this.removeitems);
			this.removeitems.clear();
			g2.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 1f));

			// Affichage des balles
			for(Balle b : this.balles) {
				g2.drawImage(b.deplacementBullet(), b.getX(), b.getY(), null);
				shooter1.contact(b);
				shooter2.contact(b);
				if(this.shooter3 != null) {shooter3.contact(b);}
				if(this.shooter4 != null) {shooter4.contact(b);}
			}
			this.balles.removeAll(this.removeballes);
			this.removeballes.clear();

			 // On affiche le FG (en 2e pour qu'il soit devant le BG)
			g2.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 1f));
			g2.drawImage(this.imgFG, 0, 0, null);

			// Affichage du score
			g2.drawImage(this.score.affiche(), 10, 10, null);
			if(!this.score.isContested()) {
				g2.setColor(Color.white);
				g2.setFont(this.fontscore);
				g2.drawString(this.score.getScoreMax()+"/" + Main.SCORE_MAX, 170, 37);
			}

			// Affichage du timer
			if(this.vhs.Stop()) {
				this.timer.time();
				g2.setColor(Color.white);
				g2.setFont(fontscore);
				g2.drawString(this.timer.afficheMinutes() + " : ", 815, 37);
				g2.drawString(this.timer.afficheSecondes(), 850, 37);
				g2.drawImage(this.clock, 775, 15, null);
			}

			// Affichage des Halos
			g2.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 0.5f));
			for(Player p : Main.joueurs) {
				if(!p.getShooter().isImune() && !p.getShooter().isMort()) {
					g2.drawImage(p.getShooter().getHalo(), p.getShooter().getXHalo(), p.getShooter().getYHalo(), null);
				}
			}
			g2.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 1f));
			//Affichage des shooter (et son arme)
			if(this.shooter1 != null) {
				if(this.shooter1.isImune()) {g2.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 0.4f));}
				if(!this.shooter1.isMort()) {g2.drawImage(this.shooter1.getArme().carryWeapon(),this.shooter1.getArme().getX(),this.shooter1.getArme().getY(), null);}
				g2.drawImage(this.shooter1.play(), this.shooter1.getX(), this.shooter1.getYaffiche(), null); // On affiche le shooter en appelant la méthode play à sa position x y
				g2.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 1f));
			}
			if(this.shooter2 != null) {
				if(this.shooter2.isImune()) {g2.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 0.4f));}
				if(!this.shooter2.isMort()) {g2.drawImage(this.shooter2.getArme().carryWeapon(),this.shooter2.getArme().getX(),this.shooter2.getArme().getY(), null);}
				g2.drawImage(this.shooter2.play(), this.shooter2.getX(), this.shooter2.getYaffiche(), null); // On affiche le shooter en appelant la méthode play à sa position x y
				g2.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 1f));
			}
			if(this.shooter3 != null) {
				if(this.shooter3.isImune()) {g2.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 0.4f));}
				if(!this.shooter3.isMort()) {g2.drawImage(this.shooter3.getArme().carryWeapon(),this.shooter3.getArme().getX(),this.shooter3.getArme().getY(), null);}
				g2.drawImage(this.shooter3.play(), this.shooter3.getX(), this.shooter3.getYaffiche(), null); // On affiche le shooter en appelant la méthode play à sa position x y
				g2.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 1f));
			}
			if(this.shooter4 != null) {
				if(this.shooter4.isImune()) {g2.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 0.4f));}
				if(!this.shooter4.isMort()) {g2.drawImage(this.shooter4.getArme().carryWeapon(),this.shooter4.getArme().getX(),this.shooter4.getArme().getY(), null);}
				g2.drawImage(this.shooter4.play(), this.shooter4.getX(), this.shooter4.getYaffiche(), null); // On affiche le shooter en appelant la méthode play à sa position x y
				g2.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 1f));
			}

			// Affichage fog
	//		this.xFog1 ++; this.xFog2++;
	//		g2.drawImage(this.imgFog1, this.xFog1, 0, null);
	//		g2.drawImage(this.imgFog2, this.xFog2, 0, null);
	//		if(this.xFog1 == 960) {
	//			this.xFog1 = 0;
	//			this.xFog2 = -960;
	//		}

			// Affichage du décompte
			if(!this.vhs.Stop()) {
				g2.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 0.6f));
				g2.drawImage(this.vhs.affiche(), 0, 0, null);
				g2.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 1f));
				g2.drawImage(this.vhs.getImgDecompte(), this.vhs.getXDecompte(), this.vhs.getYDecompte(), null);
			}

			if(this.gameover) {

				if(!this.soundGO) {Audio.playSound("Gameover1"); Audio.playSound("Gameover2"); Audio.playSound("Gameover3"); this.soundGO = true;}

				this.compteurgameover++;

				g2.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 0f));
				if(this.compteurgameover > 100 && this.compteurgameover < 200) {g2.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, (this.compteurgameover - 100)/100f));}
				if(this.compteurgameover >= 200) {g2.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 1f));}
				g2.drawImage(this.Black, 0, 0, null);

				g2.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 0.1f));
				if(this.compteurgameover > 10 && this.compteurgameover < 100) {g2.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, this.compteurgameover/100f));}
				if(this.compteurgameover >= 100) {g2.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 1f));}
				g2.drawImage(this.imgGameOver, 230, 332, null);

				if(this.compteurgameover > 300) {
					// GESTION DU MODE
					Main.Interface = 5;
					Main.menufin = new MenuFin();
					Main.menufin.setSize(960, 720);
				}
			}

	}
}
