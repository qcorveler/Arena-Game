package shootergame.jeu;

import java.awt.Color;
import java.util.ArrayList;

public class Team {

	// ATTRIBUTS //

	private int nbpoints;

	private int numero;
	private Color couleur;

	public ArrayList<Player> joueurs;

	// CONSTRUCTEUR //

	public Team(int n) {
		if(n>0 && n<5) {this.numero = n;}
		else {this.numero = 1;}

		this.nbpoints = 0;

		this.joueurs = new ArrayList<>();
		if(this.numero == 1) {this.couleur = new Color(0, 100, 220);} // BLEU
		if(this.numero == 2) {this.couleur = new Color(255, 200, 0);} // ORANGE
		if(this.numero == 3) {this.couleur = new Color(225, 10, 10);} // ROUGE
		if(this.numero == 4) {this.couleur = new Color(0, 255, 90);} // VERT
	}

	// GETTERS //

	public int getNumero() {return this.numero;}
	public int getPoints() {return this.nbpoints;}

	public Color getColor() {return this.couleur;}

	// SETTERS //

	public void addPoint() {this.nbpoints ++;}
	public void removePoint() {this.nbpoints--;}

	public void reset() {this.joueurs.clear(); this.nbpoints =0;}




}
