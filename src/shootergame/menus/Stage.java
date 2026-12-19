package shootergame.menus;

import java.awt.Image;

import javax.swing.ImageIcon;

import shootergame.bloc.Bloc;
import shootergame.jeu.Spawn;
import shootergame.jeu.Zone;

public class Stage { // Classe permettant à la fois d'afficher les maps lors de la sélection (menu 4) et de répertorier toutes les maps disponibles
	// ATTRIBUTS //

	// ---------------------------------------- AJOUTER UNE MAP ------------------------------------- //
	/* Ajouter dans le tableau des noms (names) le nom de la map (doit correspondre au nom devant le suffixe)
	 * Ajouter dans le tableau namelength la longueur du nom de la map en pixel
	 * Ajouter dans images.maps les images NOMNAME.png, NOMSTAGE_FG.png, NOMSTAGE_BG.png, NOM_FG.png et NOM_BG.png
	 * Ajouter la liste de bloc correspondant à la map en ajoutant bien l'indice de la map en dernier (correspondant à l'indice du nom dans le tableau de nom)
	 * Ajouter la liste de spawn
	 * Ajouter la liste de zones
	*/

	public static String[] names = {"REACTOR", "JUNGLE"};
	public static int[] namelength = {144, 126};

		// LISTE DE BLOCS, Chaque bloc a un stage attribué par son numéro "stage", qui correspond à l'indice du stage, chaque ligne dans le code suivant correspond à un stage en particulier, le Plafond est toujours noté au début de la ligne
	public static Bloc[] blocs = {	new Bloc(170, -100, 170, 620, 0, true), new Bloc(170, 635, 150, 620, 0, false), new Bloc(205, 515, 30, 155, 0, false), new Bloc(600, 515, 30, 155, 0, false), new Bloc(38, 355, 45, 280, 0, false), new Bloc(642, 355, 45, 280, 0, false), new Bloc(240, 195, 35, 145, 0, false), new Bloc(575, 195, 35, 145, 0, false), new Bloc(0, -100, 1000, 38, 0, true), new Bloc(921, -100, 1000, 100, 0, true),
									new Bloc(38, 670, 100, 400, 1, false), new Bloc(430, 630, 30, 90, 1, false), new Bloc(525, 670, 100, 400, 1, false), new Bloc(0, -100, 1000, 38, 1, true), new Bloc(905, -100, 1000, 100, 1, true), new Bloc(120, 510, 30, 235, 1, false), new Bloc(39, 352, 30, 80, 1, false), new Bloc(120, 195, 30, 235, 1, false), new Bloc(585, 510, 30, 235, 1, false), new Bloc(825, 352, 30, 80, 1, false), new Bloc(585, 195, 30, 235, 1, false), new Bloc(355, 352, 30, 235, 1, true), new Bloc(39, 0, 80, 235, 1, true), new Bloc(275, 0, 40, 40, 1, true),  new Bloc(670, 0, 80, 235, 1, true), new Bloc(630, 0, 40, 40, 1, true),
									};
		// LISTE DE SPAWN, Chaque stage a une liste de spawn disponible, de la même façon que les blocs, le numéro "stage" du spawn correspond à l'indice du stage
	public static Spawn[] spawns = {new Spawn(200, 600, 0), new Spawn(700, 600, 0), new Spawn(56, 300, 0), new Spawn(856, 300, 0), new Spawn(260, 164, 0), new Spawn(668, 164, 0),
									new Spawn(85, 635, 1), new Spawn(780, 635, 1), new Spawn(755, 160, 1), new Spawn(155, 160, 1), new Spawn(50, 317, 1), new Spawn(845, 317, 1)
									};
		// LISTE DE ZONES (uniquement pour le mode 2)
	public static Zone[] zones = {	new Zone(50, 150, 220, 350, 0), new Zone(740, 150, 910, 350, 0), new Zone(330, 280, 630, 500, 0),
									new Zone(150, 260, 330, 500, 1), new Zone(620, 260, 800, 500, 1), new Zone(370, 150, 570, 340, 1), new Zone(370, 415, 570, 620, 1),
									};

	private int indice;

	private ImageIcon icoStageBG;
	private Image imgStageBG;
	private ImageIcon icoStageFG;
	private Image imgStageFG;

	private ImageIcon icoName;
	private Image imgName;

	private int x, y;

	// CONSTRUCTEUR //

	public Stage(int x, int y, int i) {
		this.indice = i;
		this.x = x; this.y = y;

		this.icoStageBG = new ImageIcon(getClass().getResource("/images/maps/"+Stage.names[i]+"STAGE_BG.png"));
		this.imgStageBG = this.icoStageBG.getImage();
		this.icoStageFG = new ImageIcon(getClass().getResource("/images/maps/"+Stage.names[i]+"STAGE_FG.png"));
		this.imgStageFG = this.icoStageFG.getImage();

		this.icoName = new ImageIcon(getClass().getResource("/images/maps/"+Stage.names[i]+"NAME.png"));
		this.imgName = this.icoName.getImage();
	}

	// GETTERS //
	public int getX() {return this.x;}
	public int getY() {return this.y;}

	public int getXName() {return this.x + (423-Stage.namelength[this.indice])/2;}
	public int getYName() {return 530;}

	public int getIndice() {return this.indice;}

	// MÉTHODES //

	public Image afficheFG() {
		this.icoStageFG = new ImageIcon(getClass().getResource("/images/maps/"+Stage.names[this.indice]+"STAGE_FG.png"));
		this.imgStageFG = this.icoStageFG.getImage();
		return this.imgStageFG;
	}
	public Image afficheBG() {
		this.icoStageBG = new ImageIcon(getClass().getResource("/images/maps/"+Stage.names[this.indice]+"STAGE_BG.png"));
		this.imgStageBG = this.icoStageBG.getImage();
		return this.imgStageBG;
	}
	public Image afficheName() {
		this.icoName = new ImageIcon(getClass().getResource("/images/maps/"+Stage.names[this.indice]+"NAME.png"));
		this.imgName = this.icoName.getImage();
		return this.imgName;
	}

	public void nextIndice() {
		this.indice++;
		if(this.indice > Stage.names.length-1) {
			this.indice = 0;
		}
	}
	public void previousIndice() {
		this.indice--;
		if(this.indice < 0) {
			this.indice = Stage.names.length-1;
		}
	}
}
