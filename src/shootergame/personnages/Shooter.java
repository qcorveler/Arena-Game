package shootergame.personnages;

import java.awt.Image;
import java.util.ArrayList;
import java.util.Random;

import javax.swing.ImageIcon;

import shootergame.armes.Arme;
//import shootergame.armes.DoublePistol;
import shootergame.armes.Pistol;
import shootergame.audio.Audio;
import shootergame.balles.Balle;
import shootergame.bloc.Bloc;
import shootergame.items.Item;
import shootergame.jeu.Coordinate;
import shootergame.jeu.Main;
import shootergame.jeu.Player;
import shootergame.jeu.Spawn;
import shootergame.jeu.Team;
import shootergame.menus.Stage;
import shootergame.particules.FloatingParticule;

public class Shooter extends Personnage {

	// Attributs //

	private String nom;

	private Image imgShooter;
	private ImageIcon icoShooter;

	private int points;

	private int dxtamp; //déplacement dicté par les flèches directionnelles (Sert à mettre plus de dynamisme, notamment lors de la rencontre des obstacles)
	private int dx; // Déplacement réel
	private int frequence; // vitesse des pas (à l'affichage)

	private boolean saut; // Vrai si le shooter saute
	private boolean doublesaut; // Vrai si le shooter est dans son 2e saut (possible uniquement avec le buff Jump
	private int compteursaut;
	private int hauteursaut; //durée/hauteur du saut

	private Arme arme;
	private boolean shoot; //Vrai si le shooter shoot
	private int compteurshoot;

	private boolean recul; //Vrai si le shooter prend un recul de l'arme
	private boolean reculversDroite;
	private int compteurrecul;

	private int ySol; 		// Ordonnée du sol
	private int yPlafond;	// et du plafond

	private int PV_MAX;
	private int PV;
	private int PV_blanc;

	private int regeneration;

	private boolean mort;	// Quand ses PV tombent en dessous de 0, le shooter meurt
	private int compteurmort;

	private boolean imune; // Après avoir respawn, pendant un temps, le shooter est immunisé
	private int compteurimune;

	private int big; // permet d'afficher les shooters de façon à ce qu'ils aient tous les pieds à la même hauteur tout en gardant la même hitbox pour tous

	public ArrayList<String> buffs;
	private int dmgBuff;
	private int speedBuff;
	private boolean jumpBuff;
	private boolean infiniteMunitions;


	// Constructeurs //

	public Shooter(String nom) {
		super(0, 0, 48, 32);

		this.nom = nom;

		this.icoShooter = new ImageIcon(getClass().getResource("/images/personnages/"+nom+"Droite.png"));
		this.imgShooter = this.icoShooter.getImage();

		this.points = 0;

		this.frequence = 13;

		this.saut = false;
		this.doublesaut = false;
		this.compteursaut = 0;
		this.hauteursaut = 50;

		this.arme = new Pistol(this);

		this.shoot = false;
		this.compteurshoot = 1;

		this.recul = false;
		this.compteurrecul = 0;

		this.ySol = 750;
		this.yPlafond = -50;

		this.PV_MAX = 100;
		this.PV = 100;
		this.PV_blanc = 100;

		this.regeneration = 0;

		this.mort = false;
		this.compteurmort = 0;

		this.imune = false;
		this.compteurimune = 0;

		this.big = 0;

		this.buffs = new ArrayList<>();
		this.dmgBuff = 0;
		this.speedBuff = 0;
		this.jumpBuff = false;
		this.infiniteMunitions = false;
	}

	public Shooter() { // Pour le shooter de stockage
		super(-50, -50, 0, 0);
	}

	// GETTERS //

	public String getNom() {return this.nom;}

	public Image getImgShooter() {return this.imgShooter;}

	public int getPoints() {return this.points;}

	public int getYaffiche() {return this.y - this.big;}

	public int getDx() {return this.dx;}
	public int getDxTamp() {return this.dxtamp;}
	public int getFrequence() {return this.frequence;}

	public boolean isSaut() {return this.saut;}
	public boolean isDoubleSaut() {return this.doublesaut;}
	public int getCompteurSaut() {return this.compteursaut;}
	public int getHauteurSaut() {return this.hauteursaut;}


	public Arme getArme() {return this.arme;}
	public boolean isShoot() {return this.shoot;}
	public int getCompteurShoot() {return this.compteurshoot;}

	public int getySol() {return this.ySol;}
	public int getyPlafond() {return this.yPlafond;}

	public int getPV() {return this.PV;}
	public int getPV_MAX() {return this.PV_MAX;}
	public int getPV_blanc() {return this.PV_blanc;}

	public Team getTeam() {
		for(Player p : Main.joueurs) {
			if(p.getShooter().equals(this)) {
				return p.getTeam();
			}
		}
		return null;
	}

	public int getXHalo() {return this.x - 16;}
	public int getYHalo() {return this.y - 24;}
	public Image getHalo() {
		ImageIcon ico = new ImageIcon(getClass().getResource("/images/personnages/shooterteam" + this.getTeam().getNumero() + ".png"));
		return ico.getImage();
	}

	public int getxHB() {return this.x;} 		// HB pour Health Bar, abscisse de la barre de vie
	public int getyHB() {return this.y - 15 - this.big;}	// Ordonnée de la barre de vie
	public int getxMB() {return this.x + 6;} 	// MB pour munitions bar, abscisse de la barre de munitions
	public int getyMB() {return this.y - 19 - this.big;} 	// Ordonnée de la barre de munitions

	public boolean isMort() {return this.mort;}

	public boolean isImune() {return this.imune;}

	public String getBuff(int i) {return this.buffs.get(i);}
	public int getSpeedBuff() {return this.speedBuff;}
	public int getDmgBuff() {return this.dmgBuff;}
	public boolean hasInfiniteMunitions() {return this.infiniteMunitions;}
	public boolean hasJumpBuff() {return this.jumpBuff;}

	// SETTERS //

	public void addPoint() {this.points++;}

	public void setDx(int dx) {this.dx = dx;}
	public void setDxTamp(int t) {this.dxtamp = t;}
	public void setFrequence(int frequence) {this.frequence = frequence;}

	public void setSaut(boolean saut) {this.saut = saut;}
	public void setDoubleSaut(boolean saut) {this.doublesaut = saut;}
	public void setCompteurSaut(int c) {this.compteursaut = c;}
	public void setHauteurSaut(int h) {this.hauteursaut = h;}

	public void setArme(Arme a) {this.arme = a;}
	public void setShoot(boolean s) {this.shoot = s;}
	public void setCompteurShoot(int cs) {this.compteurshoot = cs;}

	public void setySol(int y) {this.ySol = y;}
	public void setyPlafond(int y) {this.yPlafond = y;}

	public void setPV_MAX (int p) {this.PV_MAX = p;}
	public void setPV (int p) {this.PV = p;}
	public void setPV_blanc(int p) {this.PV_blanc = p;}

	public void setPosition(Coordinate c) {this.x = c.getX(); this.y = c.getY();}

	public void hurt(int dmg, Shooter shooter) {
		this.PV -= dmg + shooter.getDmgBuff();
		this.setRegen(0);

		if(this.PV < 0) {

			if(shooter.getTeam().equals(this.getTeam())) {
				if(this.getTeam().getPoints() > 0){
					this.points--;
					this.getTeam().removePoint();
				}
			}

			else {
				if(Main.gamemode == 1) {
					shooter.addPoint();
					shooter.getTeam().addPoint();
				}
			}
		}
	}

	public void addBuff(String s) {this.buffs.add(s);}

	public void setRegen(int regen) {this.regeneration = 0;}

	public void setBig(int b) {this.big = b;}

	// MÉTHODES //

	public void spawn() {
		for (Spawn spawn : Stage.spawns) {
			if (spawn.getStage() == Main.menu4.stage.getIndice()) {
				if(!Shooterthere(spawn)) {
					this.setPosition(spawn);
					if(spawn.getX() > 960/2) {this.setVersDroite(false);}
					break;
				}
			}
		}
	}

	public void respawn() {

		this.icoShooter = new ImageIcon(getClass().getResource("/images/personnages/"+this.nom+"Droite.png"));
		this.imgShooter = this.icoShooter.getImage();

		super.versDroite = true;

		this.frequence = 13;

		this.saut = false;
		this.doublesaut = false;
		this.compteursaut = 0;
		this.hauteursaut = 50;

		this.arme = new Pistol(this);

		this.shoot = false;
		this.compteurshoot = 1;

		this.recul = false;
		this.compteurrecul = 0;

		this.ySol = 750;
		this.yPlafond = -50;

		this.PV_MAX = 100;
		this.PV = 100;

		this.regeneration = 0;

		this.mort = false;
		this.compteurmort = 0;

		this.imune = true;
		this.compteurimune = 0;

		this.PV_blanc = 100;

		this.buffs.clear();
		this.dmgBuff = 0;
		this.speedBuff = 0;
		this.jumpBuff = false;
		this.infiniteMunitions = false;

		// SPAWN
		Random rand = new Random();
		ArrayList<Spawn> s = new ArrayList<>();
		for(Spawn spawn : Stage.spawns) {
			if (spawn.getStage() == Main.menu4.stage.getIndice()) {
				s.add(spawn);
			}
		}
		int i = rand.nextInt(s.size());

		while(true) {
			if(!Shooterthere(Stage.spawns[i])) {
				this.setPosition(Stage.spawns[i]);
				if(Stage.spawns[i].getX() > 960/2) {this.setVersDroite(false);}
				break;
			}
			i = rand.nextInt(s.size());
		}


	}

	public boolean Shooterthere(Coordinate c) {
		// Shooter1
		if(Main.map.shooter1 != null) {if (c.getY() < Main.map.shooter1.getY()+ Main.map.shooter1.getHauteur() + 50 && c.getY() > Main.map.shooter1.getY() - 50 ) {
			if(c.getX() > Main.map.shooter1.getX()-50		&&		c.getX() < Main.map.shooter1.getX()+Main.map.shooter1.getLargeur() + 10 ) {
				return true;
			}
		}}
		// Shooter2
		if(Main.map.shooter2 != null) {if (c.getY() < Main.map.shooter2.getY()+ Main.map.shooter2.getHauteur() + 50 && c.getY() > Main.map.shooter2.getY() - 50 ) {
			if(c.getX() > Main.map.shooter2.getX()-50		&&		c.getX() < Main.map.shooter2.getX()+Main.map.shooter2.getLargeur() + 10 ) {
				return true;
			}
		}}
		// Shooter3
		if(Main.map.shooter3 != null) {if (c.getY() < Main.map.shooter3.getY()+ Main.map.shooter3.getHauteur() + 50 && c.getY() > Main.map.shooter3.getY() - 50 ) {
			if(c.getX() > Main.map.shooter3.getX()-50		&&		c.getX() < Main.map.shooter3.getX()+Main.map.shooter3.getLargeur() + 10 ) {
				return true;
			}
		}}
		// Shooter4
		if(Main.map.shooter4 != null) {if (c.getY() < Main.map.shooter4.getY()+ Main.map.shooter4.getHauteur() + 50 && c.getY() > Main.map.shooter4.getY() - 50 ) {
			if(c.getX() > Main.map.shooter4.getX()-50		&&		c.getX() < Main.map.shooter4.getX()+Main.map.shooter4.getLargeur() + 10 ) {
				return true;
			}
		}}
		return false;
	}

	public void deplacementShooter() {this.setX(this.getX() + this.getDx());}

	public void contact(Bloc bloc) {

		// contact horizontal
		if(bloc.getY()<this.getY() + this.getHauteur() - 5 && bloc.getY() + bloc.getHauteur() > this.getY()) {
			if((super.contactDroite(bloc)&& this.isVersDroite()) || (super.contactGauche(bloc)&& !this.isVersDroite())) {

				this.dx = 0;
				this.marche = false;
			}else {
				this.dx = this.dxtamp;
				if(this.dx !=0) {
					this.marche = true;
				}
			}
		}
		// contact avec un bloc en dessous
		if(bloc.getY()>this.getY()){
			if(super.contactDessous(bloc) && this.saut) { // Le shooter saute sur un bloc
				this.ySol = bloc.getY();
			}else if (!super.contactDessous(bloc)) { // Si il n'y a pas de bloc en dessous
				this.ySol = 750; // On met le sol au minimum
				if(!this.saut) { // Si le saut n'est pas activé (on tombe d'un bloc par ex)
					this.saut = true; // On l'active
					this.compteursaut = this.hauteursaut +1; // On met direct le compteur à 36 pour tomber
				}
			}
		}
		// contact avec un bloc au dessus
		if(super.contactDessus(bloc)) {
			this.yPlafond = bloc.getY()+bloc.getHauteur();
		}else if (!super.contactDessus(bloc) && !this.saut) {
			this.yPlafond = -50;
		}
	}

	public void contact(Item item) {
		if	   (this.x + this.largeur > item.getX()+item.getXi() && this.x < item.getX()+item.getXi()+item.getLargeur()
				&& this.y + this.hauteur > item.getY()+item.getYi() && this.y < item.getY()+item.getXi()+item.getHauteur()) {
			if(!this.isMort()) {
				item.looted(this);
			}
		}
	}

	public void contact(Balle b) {
		if	   (this.x + this.largeur > b.getX()+b.getXB() && this.x < b.getX()+b.getXB()+b.getLargeur()
				&& this.y + this.hauteur > b.getY()+b.getYB() && this.y < b.getY()+b.getXB()+b.getHauteur()) {
			if (!b.getShooter().getTeam().equals(this.getTeam())) {

				if(!this.mort && !this.imune) {
					this.PV = this.PV - b.getDmg() - b.getShooter().getDmgBuff();
					this.regeneration = 0;
					Main.map.removeballes.add(b);
					if(b.isExplosive()) {b.explose();}
					else if (this.PV <= 0) {
						if(Main.gamemode == 1) {
							b.getShooter().getTeam().addPoint();
							b.getShooter().addPoint();
						}
					}
				}
			}
			else if(b.isHealing()) {

				if(this.PV < this.PV_MAX) {

					this.PV += b.getHeal();
					this.PV_blanc = this.PV;
					Audio.playSound("heal");
					Main.map.removeballes.add(b);

					if(this.PV > this.PV_MAX) {
						this.PV = this.PV_MAX;
						this.PV_blanc = this.PV_MAX;
					}
				}
			}
		}
	}

	public void shoot() { //permet au personnage de tirer avec son arme

		this.compteurshoot++;

		if(this.shoot) {

			// Vitesse de déplacement réduite quand on tir
			if(this.marche) {

				if(this.versDroite) {this.dxtamp = 2 + this.speedBuff;}
				else {this.dxtamp = -2 - this.speedBuff;}

			}
			// Tir
			if(this.compteurshoot >= this.arme.getRecharge()) {

				this.arme.shoot();
				this.compteurshoot = 0;

				this.recul = true; // Activation du recul au momen du tir

				if(this.versDroite) {this.reculversDroite = false;}
				else {this.reculversDroite = true;}
			}
		}else {
			// Remise à la bonne vitesse de marche
			if(this.marche) {

				if(this.versDroite) {this.dxtamp = 4 + this.speedBuff;}
				else {this.dxtamp = -4 - this.speedBuff;}

			}
		}
	}

	public boolean proche(Bloc bloc) { //on teste si bloc est proche
		if(((this.x > bloc.getX() - 10 && this.x < bloc.getX() + bloc.getLargeur() + 10) || (this.x + this.largeur > bloc.getX() - 10 && this.x + this.largeur < bloc.getX() + bloc.getLargeur() + 10))
			&& ((this.y < bloc.getY() + bloc.getHauteur() + 10 && this.y > bloc.getY() - 10) || (this.y + this.hauteur < bloc.getY() + bloc.getHauteur() + 10 && this.y + this.hauteur > bloc.getY() - 10) )) {
			return true;
		}
		return false;
	}

	public void recul() {
		if(this.recul) { // Si le shooter se prend un recul
			this.compteurrecul ++;
			if (this.compteurrecul < this.arme.getRecul()) { // Condition pour continuer à reculer

				if (this.reculversDroite) { // Si il a tiré vers la gauche

					if (this.x + this.largeur + this.arme.getRecul()/this.compteurrecul < 921 ) { // Si le shooter n'est pas collé au mur de droite

						boolean contact = false;
						int xfin = 0;
						for(Bloc b : Main.map.blocs) {
							if (this.contactDroite(b)) {
								contact = true;
								xfin = b.getX() - this.getLargeur();
							}
						}

						if (contact) { // Si il est en contact avec un bloc
							this.x = xfin; // On le bloque à la bonne position
							this.compteurrecul = this.arme.getRecul(); // on arrête le recul
						}

						else {this.x = this.x + this.arme.getRecul()/this.compteurrecul;} // Si il ne se prend aucun mur, on le fait reculer normalement
					}

					else {this.x = 921 - this.largeur; this.compteurrecul = this.arme.getRecul();} // Si le tir le propulse hors de la map, on le met au bord et on arrête le recul

				}else { // S'il a tiré à droite (et se déplace donc vers la gauche)

					if (this.x - this.arme.getRecul()/this.compteurrecul > 38 ) { // si il n'est pas collé au mur de gauche

						boolean contact = false;
						int xfin = 0;
						for(Bloc b : Main.map.blocs) {
							if (this.contactGauche(b)) {
								contact = true;
								xfin = b.getX() + b.getLargeur();
							}
						}

						if (contact) { // si il se prend un bloc
							this.x = xfin; // on le bloque à la bonne position
							this.compteurrecul = this.arme.getRecul(); // on arrête le recul
						}
						else {this.x = this.x - this.arme.getRecul()/this.compteurrecul;} // S'il ne se prend aucun mur, il recule normalement

					}
					else {this.x = 38; this.compteurrecul = this.arme.getRecul();} // si le tir le propulse à gauche de la map, on le bloque au mur de gauche
				}

			}else { // Arrêt du recul
				this.recul = false;
				this.compteurrecul = 0;
			}
		}
	}

	public void getBuffed(String s) {

		if(s.equals("Health")) { // Buff de vie
			this.PV_MAX = 150;
			this.PV = this.PV_MAX;
			this.PV_blanc = this.PV_MAX;

			Main.map.particules.add(new FloatingParticule("hp", this.x, this.y - 30, 50, 1, 20));
		}

		if(s.equals("Damage")) { // Buff de dégats
			this.dmgBuff = 5;

			Main.map.particules.add(new FloatingParticule("dmg", this.x-5, this.y - 30, 50, 1, 20));
		}

		if(s.equals("Speed")) { // Buff de Speed
			this.speedBuff = 2;
			this.frequence = 11;

			Main.map.particules.add(new FloatingParticule("speed", this.x -20, this.y - 30, 50, 1, 20));
		}

		if(s.equals("Jump")) { // Buff de double saut / Saut amélioré
			this.jumpBuff = true;

			Main.map.particules.add(new FloatingParticule("jump", this.x -15, this.y - 30, 50, 1, 20));
		}

		if(s.equals("Munitions")) { // Buff de munition
			this.infiniteMunitions = true;

			Main.map.particules.add(new FloatingParticule("ammo", this.x-15, this.y - 30, 50, 1, 20));
		}


	}

	public Image play() {

		ImageIcon ico;
		Image img = null;
		String str;

		// AFFICHAGE DES PV_blancs
		if(this.PV_blanc > this.PV) {this.PV_blanc--;}

		// MORT
		if(this.PV <= 0) {
			if(!this.mort) {
				this.mort = true;
				Audio.playSound("kill");
			}

			ico = new ImageIcon(getClass().getResource("/images/personnages/Dead.png"));
			this.imgShooter = ico.getImage();
			this.hauteursaut = 10;
			if(this.compteurmort == 0) {Main.map.particules.add(new FloatingParticule("dead", this.x - 20, this.y - 80, 300, 1, 14));}


		}

		if(!this.mort) {

			if(this.imune) {
				this.compteurimune++;
				if(this.compteurimune > 300) {this.imune = false;}
			}

			// REGENERATION
			this.regeneration ++;
			if(this.regeneration > 200 && this.PV < this.PV_MAX) {
				this.PV++; this.PV_blanc = this.PV;
				this.regeneration = 190; // Plus ce nombre sera proche de 200, plus la régénération de pv sera rapide
			}

			//TÉLÉPORTATION EN HAUT
			if(this.y > 715) {this.y = -50;}

			// TIR
			if(!this.imune) {this.shoot();}

			// PLUS DE MUNITIONS
			if(this.getArme().getMunitions() == 0) {
				Pistol P = new Pistol(this);
				this.setArme(P);
			}
			// RECUL DE L'ARME
			this.recul();

			// CHUTE
			if(this.ySol > this.getY() + this.getHauteur() && !this.saut) {this.saut = true; this.compteursaut = this.hauteursaut;}

			// SAUT
			if(this.saut) {
				this.compteursaut ++;
				//Montée du saut
				if(this.compteursaut <= this.hauteursaut) {
					if (this.getY() > this.yPlafond) {this.setY(this.getY() - (this.hauteursaut - this.compteursaut)/(this.hauteursaut/8));} // Cette "formule" permet de faire des sauts plus réalistes, le saut ralenti en arrivant en haut
					else {this.compteursaut = this.hauteursaut + 1;}

					if (this.isVersDroite()) {str = "/images/personnages/"+this.nom+"Droite.png";}
					else {str = "/images/personnages/"+this.nom+"Gauche.png";}
				}
				// Retombée du saut
				else if (this.getY()+this.getHauteur() < this.ySol) {this.setY	(this.getY()+ 6 + (-(int)Math.exp(-((this.compteursaut - this.hauteursaut)/10 - Math.log(2)))));
					if (this.isVersDroite()) {str = "/images/personnages/"+this.nom+"Droite.png";}
					else {str = "/images/personnages/"+this.nom+"Gauche.png";}
				}
				// Saut terminé
				else {
					if (this.isVersDroite()) {str = "/images/personnages/"+this.nom+"Droite.png";}
					else {str = "/images/personnages/"+this.nom+"Gauche.png";}
					this.saut = false;
					this.doublesaut = false;
					this.compteursaut = 0;
					this.y = this.ySol - this.hauteur;
				}

				// Affichage du shooter
				ico = new ImageIcon(getClass().getResource(str));
				img = ico.getImage();
				return img;

			// MARCHE
			}else {return super.marche(this.nom, this.frequence);}
		}else {
			// MORT -----------------------------------------
			this.compteurmort++; // Compte le temps passé mort, respawn au bout de 300 ticks

			//Montée du saut
			if(this.compteurmort <= this.hauteursaut) {
				if (this.getY() > this.yPlafond) {
					this.setY(this.getY() - (this.hauteursaut - this.compteurmort)/(this.hauteursaut/8)); // Cette "formule" permet de faire des sauts plus réalistes, le saut ralenti en arrivant en haut
				}else {this.compteurmort = this.hauteursaut + 1;}
			}
			// Retombée du saut
			else if (this.getY()+this.getHauteur() < this.ySol) {
				this.setY	(this.getY()+ 6 + (-(int)Math.exp(-((this.compteurmort - this.hauteursaut)/10 - Math.log(2)))));
			}

			if(this.compteurmort > 300) {this.respawn();}

			return this.imgShooter;
		}
	}

}
