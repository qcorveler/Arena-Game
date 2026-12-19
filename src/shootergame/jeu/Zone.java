package shootergame.jeu;

import java.awt.Color;
import java.util.ArrayList;
import java.util.Random;

import shootergame.personnages.Shooter;

public class Zone {

	// ATTRIBUTS //

	private final Color GRIS = new Color(150, 150, 150);

	private int x1, y1; // Coordonnées du point en haut à gauche
	private int x2, y2; // Coordonnées du point en bas à droite

	private int stage;

	private Color color; // Couleur à mettre

	private int compteurzone;
	private int compteurpoint;

	private boolean contested;
//	private Particule p;

	private ArrayList<Shooter> shooters;

	// CONSTRUCTEUR //

	public Zone(int x1, int y1, int x2, int y2, int stage) {
		this.x1 = x1;
		this.y1 = y1;
		this.x2 = x2;
		this.y2 = y2;

		this.stage = stage;

		this.color = GRIS;

		this.compteurzone = 0;

		this.contested = false;

		this.shooters = new ArrayList<>();

	}

	// GETTERS //
	public int getX1() {return this.x1;}
	public int getY1() {return this.y1;}
	public int getX2() {return this.x2;}
	public int getY2() {return this.y2;}

	public int getStage() {return this.stage;}

	public int getLargeur() {return Math.abs(this.x1 - this.x2);}
	public int getHauteur() {return Math.abs(this.y1 - this.y2);}

	public Color getColor() {return this.color;}

	// MÉTHODES //

	public boolean contient (Shooter s) {
		return (s.getX() + s.getLargeur() > this.x1 && s.getX() < this.x2 && s.getY() + s.getHauteur() > this.y1 && s.getY() < this.y2);
	}

	public void zone() {
		this.compteurzone++;
		this.compteurpoint++;

		this.shooters.clear(); // On vide la liste de shooter dans la zone

		for (Player p : Main.joueurs) {
			if (!p.getShooter().isImune() && !p.getShooter().isMort() && this.contient(p.getShooter())) {
				this.shooters.add(p.getShooter()); // On la reremplit
			}
		}
		// La zone est elle vide ?
		if(this.shooters.isEmpty()) {
			this.color = GRIS;
		}else {
			this.color = this.shooters.get(0).getTeam().getColor();
		}

		// La zone est elle contestée ?
		this.contested = false;
		for(Shooter s : this.shooters) {
			if(!s.getTeam().getColor().equals(this.color)) {
				this.contested = true;
				this.color = GRIS;
			}
		}

		// Augmentation des points
		if(!this.contested) {
			if(this.compteurpoint > 100) {
				for(Shooter s : this.shooters) {
					if(s.getTeam().getPoints() <Main.SCORE_MAX) {
						s.getTeam().addPoint();
						s.addPoint();
					}
				}
				this.compteurpoint = 0;
			}
		}

		// Changement de zone inopiné
		if(this.compteurzone > 2000) {
			this.compteurzone = 0;
			this.compteurpoint = 0;
			this.contested = false;
			this.color = GRIS;

			Random rand = new Random();
			int id = rand.nextInt(Main.map.zones.size());
			while (id == Main.map.getIdZone()) {
				id = rand.nextInt(Main.map.zones.size());
			}
			Main.map.setIdZone(id);
		}
	}



}
