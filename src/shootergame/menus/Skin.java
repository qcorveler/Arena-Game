package shootergame.menus;

import java.awt.Image;

import javax.swing.ImageIcon;

import shootergame.boutons.ArrowSkin;
import shootergame.boutons.TeamBouton;
import shootergame.jeu.Coordinate;
import shootergame.jeu.Main;

public class Skin {

	// ATTRIBUTS //

	// ------------------------ AJOUTER UN SKIN ---------------------------------- //
	/* Récupérer le skin sous ses 4 formes à la taille la plus proche de 48 36 ou 48 32, récuperer le skin sous forme droite à la largeur 80, récuperer le nom du skin à la hauteur 15
	 * Insérer les petits skins dans images.personnages sous les noms NomDroite.png, NomGauche.png, NomDroite2.png, NomGauche2.png et
	 * 		insérer le plus grand ainsi que le nom dans images.skins sous les noms NomSkin.png et NomName.png
	 * Noter le nom sous le bon format dans le tableau des noms ci-dessous
	 * Noter la longueur du nom en pixel et la hauteur du skin en pixel dans les tableaux
	 * */

	public static String[] names = {"No", "Reaper", "Ghost", "Bunny", "Pirate", "Ninja", "Hunter", "Duck", "Pengi", "Microbe"};
	public static int[] nameslenght = {124, 100, 79, 85, 88, 74, 102, 66, 72, 100};
	public static int[] skinsheight = {80, 53, 63, 73, 57, 49, 65, 65, 64, 72};

	private ImageIcon icoSkin;
	private Image imgSkin;

	private ImageIcon icoName;
	private Image imgName;

	private int x, y;

	private int indice; // Indice du skin, correspondant à l'indice dans les tableaux statiques de la classe
	private int position; // entier entre 1 et 4 qui détermine dans quel encadré le skin est (de droite à gauche)

	private ArrowSkin arrowleft;
	private ArrowSkin arrowright;

	private TeamBouton teambouton;

	private boolean winner;
	private int jump;

	private boolean menu3;

	private int playerid; // Numéro du joueur (P1 a pour indice 1), ne correspond pas toujours à la position, si il y a des places vides


	// CONSTRUCTEUR //

	public Skin(int x, int y, int i, int pos) {

		this.x = x; this.y = y;
		this.indice = i;

		this.position = pos;
		this.playerid = pos;

		this.icoSkin = new ImageIcon(getClass().getResource("/images/skins/"+Skin.names[i]+"Skin.png"));
		this.imgSkin = this.icoSkin.getImage();

		this.icoName = new ImageIcon(getClass().getResource("/images/skins/"+Skin.names[i]+"Name.png"));
		this.imgName = this.icoName.getImage();

		this.arrowleft = new ArrowSkin(this.x - 40, 300, false, this.position);
		this.arrowright = new ArrowSkin(this.x + 90, 300, true, this.position);

		this.teambouton = new TeamBouton(this.x, 450, pos, pos);

		this.menu3 = true;

	}

	public Skin(int x, int y, String s, int pid) {
		this.x = x; this.y = y;

		for(int i = 0; i<Skin.names.length;i++) {
			if(Skin.names[i].equals(s)) {this.indice = i;}
		}
		this.icoSkin = new ImageIcon(getClass().getResource("/images/skins/"+s+"Skin.png"));
		this.imgSkin = this.icoSkin.getImage();

		this.playerid = pid;

		this.winner = false;
		this.jump = 10;

		this.menu3 = false;
	}



	// GETTERS //

	public int getX() {return x;}
	public int getY() {return this.y - Skin.skinsheight[this.indice];}

	public int getXName() {return this.x - 30 + (140-Skin.nameslenght[this.indice])/2;}
	public int getYName() {return this.y + 20;}

	public int getXP() {return this.x+25;}
	public int getYP() {return 220;}

	public ArrowSkin getArrowLeft() {return this.arrowleft;}
	public ArrowSkin getArrowRight() {return this.arrowright;}

	public TeamBouton getTeamBouton() {return this.teambouton;}

	public int getPosition() {return this.position;}
	public int getPlayerId() {return this.playerid;}

	public int getIndice() {return this.indice;}

	public int getTeam() {return this.teambouton.getTeam();}

	// SETTERS //

	public void setX(int x) {this.x = x;}
	public void setY(int y) {this.y = y;}
	public void setImg(Image img) {this.imgSkin = img;}
	public void setArrowsVisible(boolean b) {this.arrowleft.setVisible(b); this.arrowright.setVisible(b);}

	public void setPosition(int x, int y) {this.x = x; this.y = y;}

	public void setWinner(boolean f) {this.winner = f;}

	// MÉTHODES //

	public Image afficheSkin() {
		ImageIcon ico = new ImageIcon(getClass().getResource("/images/skins/"+Skin.names[this.indice]+"Skin.png"));
		this.imgSkin = ico.getImage();

		if(this.menu3) {
			if(this.indice == 0) {
				ImageIcon icoE = new ImageIcon(getClass().getResource("/images/menus/NoPlayer.png"));
				Image img = icoE.getImage();
				if(this.position == 1) {Main.menu3.setImgE1(img);}
				if(this.position == 2) {Main.menu3.setImgE2(img);}
				if(this.position == 3) {Main.menu3.setImgE3(img);}
				if(this.position == 4) {Main.menu3.setImgE4(img);}
				this.teambouton.setVisible(false);
			}else {
				this.teambouton.ChangeEncadrement();
				this.teambouton.setVisible(true);
			}
		}
		if(this.winner) {
			if(this.jump <= 10) {
				this.y -=this.jump;
			}
			this.jump -= 1;
			if(this.jump < -10) {
				this.jump = 15;
			}
		}

		return this.imgSkin;
	}

	public Image afficheName() {
		ImageIcon ico = new ImageIcon(getClass().getResource("/images/skins/"+Skin.names[this.indice]+"Name.png"));
		this.imgName = ico.getImage();
		return this.imgName;
	}

	public Image afficheP() {
		if(!this.NoPlayer()) {
			ImageIcon icoP;
			Image imgP;
			String str;
			int p = 1;
			for(Skin s : Main.menu3.skins) {
				if(!s.NoPlayer() && s.getPosition()<this.position) {
					p++;
				}
			}
			str = "/images/menus/p" + p +".png";
			icoP = new ImageIcon(getClass().getResource(str));
			imgP = icoP.getImage();
			this.playerid = p;
			return imgP;
		}else {
			this.playerid = 0;
			return null;
		}
	}

	public boolean contient(Coordinate pointer) {
		if(pointer.getX() > this.x - 40 && pointer.getX() < this.x + 120
				&& pointer.getY() > 250 && pointer.getY() < 430 ) {
			return true;
		}
		return false;
	}

	public boolean NoPlayer() {return this.indice==0;}

	public void nextIndice() {
		this.indice++;
		if(this.indice > Skin.names.length-1) {
			this.indice = 0;
		}
	}
	public void previousIndice() {
		this.indice--;
		if(this.indice < 0) {
			this.indice = Skin.names.length-1;
		}
	}

}
