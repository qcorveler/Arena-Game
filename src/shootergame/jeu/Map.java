package shootergame.jeu;

import java.awt.Graphics;
import java.awt.Image;
import java.util.ArrayList;

import javax.swing.ImageIcon;
import javax.swing.JPanel;

import shootergame.armes.Arme;
import shootergame.armes.DoublePistol;
import shootergame.armes.DualShotGun;
import shootergame.armes.GrenadeLauncher;
import shootergame.armes.HealGun;
import shootergame.armes.Pistol;
import shootergame.armes.SMG;
import shootergame.armes.ShotGun;
import shootergame.balles.Balle;
import shootergame.bloc.Bloc;
import shootergame.items.Item;
import shootergame.menus.Vhs;
import shootergame.particules.Particule;
import shootergame.personnages.Shooter;

@SuppressWarnings("serial")
public abstract class Map extends JPanel {

	protected Thread chronoJeu;

	protected ImageIcon icoBG;
	protected ImageIcon icoFG;
	protected Image imgBG;
	protected Image imgFG;

	protected Vhs vhs;

	protected boolean gameover;
	protected int compteurgameover;
	protected Image imgGameOver;

	protected Image Black;

	public Shooter shooter1; 					// Joueur 1
	public Shooter shooter2;					// Joueur 2
	public Shooter shooter3;					// Joueur 3
	public Shooter shooter4;					// Joueur 4

	public ArrayList<Bloc> blocs; 				// Liste de blocs

	public ArrayList<Arme> armes;

	public ArrayList<Balle> balles; 			// Liste de balles à afficher
	public ArrayList<Balle> removeballes; 	// Liste de balles à enlever de la liste précédente

	public ArrayList<Particule> particules;		// Liste de particules
	public ArrayList<Particule> removeparticules; // Liste de particules à enlever de la liste précédente

	public ArrayList<Item> items;				// Liste d'items
	public ArrayList<Item> removeitems;			// Liste d'items à retirer

	public ArrayList<Zone> zones;
	protected int idzone;

	protected Timer timer;

	// CONSTRUCTEUR //
	public Map() {
		super();

		this.icoBG = new ImageIcon(getClass().getResource("/images/maps/REACTOR_BG.png")); 	// adresse de l'arrière plan (BG)
		this.imgBG = this.icoBG.getImage(); 												// on associe l'image de l'icone à la variable image

		this.icoFG = new ImageIcon(getClass().getResource("/images/maps/REACTOR_FG.png"));	// adresse du premier plan (FG)
		this.imgFG = this.icoFG.getImage();

		this.vhs = new Vhs(3);
		this.gameover = false;
		this.compteurgameover = 0;

		ImageIcon icoGO = new ImageIcon(getClass().getResource("/images/score/game_over.png"));
		this.imgGameOver = icoGO.getImage();

		ImageIcon icoBlack = new ImageIcon(getClass().getResource("/images/menus/black.png"));
		this.Black = icoBlack.getImage();

//		// ---------------------------- PROVISOIRE -------------------------- //
//
//
//		// ------------------------------------------------------------------- //

		// Instanciation de la liste de blocs
		this.blocs = new ArrayList<>();

		// Instanciation de la liste d'armes
		this.armes = new ArrayList<>();

		// Ajout des armes disponibles;
		Shooter stockage = new Shooter(); // shooter de stockage, invisible qui va conserver toutes les armes
		this.armes.add(new Pistol(stockage));
		this.armes.add(new DoublePistol(stockage));
		this.armes.add(new GrenadeLauncher(stockage));
		this.armes.add(new HealGun(stockage));
		this.armes.add(new SMG(stockage));
		this.armes.add(new ShotGun(stockage));
		this.armes.add(new DualShotGun(stockage));

//		 Instanciation de la liste de balles;
		this.balles = new ArrayList<>();
		this.removeballes = new ArrayList<>(); // Liste des balles à retirer de l'écran

		// Instanciation de la liste de particules
		this.particules = new ArrayList<>();
		this.removeparticules = new ArrayList<>();

		// Instanciation de la liste d'items
		this.items= new ArrayList<>();
		this.removeitems = new ArrayList<>();

		// AJOUT DU KEYLISTENER //
		this.setFocusable(true);
		this.requestFocusInWindow();
		this.addKeyListener(new ClavierJeu());

		Main.fenetre.setContentPane(this);
		this.requestFocusInWindow();

		// AJOUT DU THREAD // (on relie à la méthode chrono pour la boucle infinie)
		this.chronoJeu = new Thread(new Chrono());
		this.chronoJeu.start();

	}

	// SETTERS //

	public void setImg(String n) {
		String str = "/images/maps/";
		this.icoBG = new ImageIcon(getClass().getResource(str + n + "_BG.png"));
		this.icoFG = new ImageIcon(getClass().getResource(str + n + "_FG.png"));
		this.imgBG = this.icoBG.getImage();
		this.imgFG = this.icoFG.getImage();
	}

	public void gameover() {
		this.gameover = true;
	}

	public void setIdZone(int i) {this.idzone = i; if(this.idzone >= this.zones.size() || this.idzone < 0) {this.idzone = 0;}}

	// GETTERS //

	public Vhs getVhs() {return this.vhs;}
	public boolean isOver() {return this.gameover;}

	public int getIdZone() {return this.idzone;}
	public Timer getTimer() {return this.timer;}

	// MÉTHODES //

	@Override
	public void paintComponent(Graphics g) {
		super.paintComponent(g);
	}

	public void setShooter(int i, Shooter s) {
		if(i == 1) {this.shooter1 = s;}
		if(i == 2) {this.shooter2 = s;}
		if(i == 3) {this.shooter3 = s;}
		if(i == 4) {this.shooter4 = s;}
	}
}
