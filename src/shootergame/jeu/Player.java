package shootergame.jeu;

import shootergame.personnages.Shooter;

public class Player {

	// ATTRIBUTS //

	private Team team;

	private String shooterName;
	private Shooter shooter;

	private int id; // Nombre entre 1 et 4 correspondant au joueur (ex P1 aura l'id 1)

	// CONSTRUCTEUR //

	public Player(int id) {
		this.id = id;
		this.shooter = null;
	}
	// GETTERS AND SETTERS //

	public String getShooterName() {return this.shooterName;}
	public Team getTeam() {return this.team;}
	public int getId() {return this.id;}
	public Shooter getShooter() {return this.shooter;}
	public int getScore() {return this.shooter.getPoints();}

	public void setShooterName(String n) {this.shooterName = n;}
	public void setTeam(Team t) {this.team = t;}
	public void setShooter(Shooter s) {this.shooter = s;}

	// MÉTHODES //
	public boolean Win() {
		if(this.team.getPoints() == Main.SCORE_MAX) {
			return true;
		}
		else {
			int scoremax = 0;
			for(Team t : Main.teams) {
				scoremax = Math.max(t.getPoints(), scoremax);
			}
			if(this.team.getPoints() == scoremax) {
				return true;
			}
			else {
				return false;
			}
		}
	}
}
