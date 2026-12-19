package shootergame.jeu;

public class Timer {

	// ATTRIBUTS //

	private int minutes;
	private int secondes;
	private int compteurtimer;

	private int secondespassees;


	// Constructeur //

	public Timer() {
		this.minutes = 9;
		this.secondes = 59;
		this.compteurtimer = 0;
		this.secondespassees = 0;
	}

	// GETTERS //

	public int getMinutes() {return this.minutes;}
	public String afficheMinutes() {return ""+this.minutes;}
	public int getSecondes() {return this.secondes;}
	public String afficheSecondes() {if(this.secondes < 10) {return "0"+this.secondes;} else return ""+this.secondes;}

	public int getSecondesPassees() {return this.secondespassees;}

	// MÉTHODES //

	public void time() {
		if(!Main.map.isOver()) {
			this.compteurtimer++;

			if(this.compteurtimer > 95) {
				this.compteurtimer = 0;
				this.secondes --;
				this.secondespassees ++;
				if (this.secondes < 0) {
					this.secondes = 59;
					this.minutes --;
					if(this.minutes < 0) {Main.map.gameover();}
				}
			}
		}
	}
}
