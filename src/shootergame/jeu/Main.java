package shootergame.jeu;

import java.awt.event.KeyListener;
import java.awt.event.MouseListener;
import java.util.ArrayList;

import javax.swing.JFrame;
import javax.swing.WindowConstants;

import shootergame.menus.ClavierMenu1;
import shootergame.menus.Menu1;
import shootergame.menus.Menu2;
import shootergame.menus.Menu3;
import shootergame.menus.Menu4;
import shootergame.menus.MenuFin;
import shootergame.menus.SourisMenu2;
import shootergame.menus.SourisMenu3;
import shootergame.menus.SourisMenu4;
import shootergame.menus.SourisMenuFin;

public class Main {

	/*** JEU ARENA
	 * Jeu de type shooter 2D où les joueurs se battent sur une map à la smash bros ou brawlhalla avec des armes à projectiles
	 * Le jeu est développé avec 3 modes différents (dont uniquement 2 fonctionnent pour le moment) et peut êre joué jusqu'à 4 joueurs
	 *
	 * Toutes les éléments graphiques ont été empruntés au jeu ARENA développé sur Scratch par theChAOTiC (CF https://scratch.mit.edu/projects/139025103/)
	 * Mon but sur ce projet a été de recréé ce jeu en le programamnt en Java afin de mieux prendre en main ce langage de programmation
	 * L'idée d'un jeu de type shooter m'était déjà venue avant mais j'étais limité par l'interface graphique (je ne suis pas un artiste)
	 * En aucun cas ce jeu n'a vocation a être vendu ou même distribué à grande échelle
	 *
	 * 		Possibilités pour améliorer le jeu :
	 * 			Ajouter des maps -> CF Classe Stage
	 * 			Ajouter des Skins -> CF Classe Skin
	 * 			Ajouter des armes -> CF Classe Arme
	 * 			Ajouter des items -> CF Classe Item
	 *
	 * 			Nouveaux Modes ? 	Man Hunt mode -> un joueur en surbrillance est le seul à rapporter des points pour les autres joueurs
	 * 													plus de vie / plus de puissance / autre bonus
	 * 													ses kills valent double
	 * 													le joueur chassé change régulièrement
	 * 								Gun Game mode -> Le gun change à chaque kill et le but et de réaliser un kill avec toutes les armes
	 * 													du jeu
	 *
	 * ***/

	/*** Attributs : la map et les menus ***/

	public static JFrame fenetre;

	public static KeyListener ClavierMenu1 = new ClavierMenu1();
	public static MouseListener SourisMenu2 = new SourisMenu2();
	public static MouseListener SourisMenu3 = new SourisMenu3();
	public static MouseListener SourisMenu4 = new SourisMenu4();
	public static MouseListener SourisMenuFin = new SourisMenuFin();

	public static Map map;
	public static Menu1 menu1; 		// Interface de début
	public static Menu2 menu2; 		// Choix du mode
	public static Menu3 menu3;		// Choix des joueurs
	public static Menu4 menu4;		// Choix de la map
	public static MenuFin menufin; 	// affichage des scores

	public static int Interface;	// 1 -> Menu1, 2 -> Menu2, 3 -> Menu3, 9 -> Map
	public static int SCORE_MAX = 30;

	public static int gamemode;		// 1 -> DeathMatch, 2 -> ZoneDefense, 3 -> Survival

	public static boolean mute = false;

	public static ArrayList<Player> joueurs = new ArrayList<>();

	public static Team[] teams = {new Team(1), new Team(2), new Team(3), new Team(4)};

	public static void mute() {
		if(Main.mute) {Main.mute = false;}
		else {Main.mute = true;}
	}

	public static void main(String[] args) {


		/*** Création de la fenêtre de jeu ***/

		Main.fenetre = new JFrame("ShooterGame"); // Nouvelle fenêtre

		Main.fenetre.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE); //Action à réaliser si fermeture de la fenêtre
		Main.fenetre.setSize(960, 740); // Size
		Main.fenetre.setLocationRelativeTo(null);
		Main.fenetre.setResizable(false); // On ne permet pas de redimensionner la fenêtre psq le BG ne s'adaptera pas
		Main.fenetre.setAlwaysOnTop(true); // Permet à la fenêtre d'être toujours au FG (même si on clique derrière)

		//Instanciation du menu
		Main.menu1 = new Menu1();
		Main.fenetre.setContentPane(Main.menu1); // On associe le menu à la fenêtre
		Main.Interface = 1;
		Main.gamemode = 0;
		Main.fenetre.setVisible(true);

	}

}
