package shootergame.jeu;

import java.awt.Image;

import javax.swing.ImageIcon;

public class Score {

	// ATTRIBUTS //

	private int score1; // Score de la team 1
	private int score2; // Score de la team 2
	private int score3;
	private int score4;

	private int scoremax;

	private boolean contested;

	private Image imgScore1;
	private Image imgScore2;
	private Image imgScore3;
	private Image imgScore4;
	private Image imgContested;

	public Score() {
		this.score1 = 0;
		this.score2 = 0;
		this.score3 = 0;
		this.score4 = 0;
		this.scoremax = 0;

		this.contested = false;

		ImageIcon ico1 = new ImageIcon(getClass().getResource("/images/score/t_1.png"));
		this.imgScore1 = ico1.getImage();
		ImageIcon ico2 = new ImageIcon(getClass().getResource("/images/score/t_2.png"));
		this.imgScore2 = ico2.getImage();
		ImageIcon ico3 = new ImageIcon(getClass().getResource("/images/score/t_3.png"));
		this.imgScore3 = ico3.getImage();
		ImageIcon ico4 = new ImageIcon(getClass().getResource("/images/score/t_4.png"));
		this.imgScore4 = ico4.getImage();
		ImageIcon ico0 = new ImageIcon(getClass().getResource("/images/score/t_0.png"));
		this.imgContested = ico0.getImage();
	}

	// GETTERS //
	public int getScoreMax() {return this.scoremax;}
	public boolean isContested() {return this.contested;}

	public int getScore() {
		for (Team t : Main.teams) {
			if(Main.map.zones.get(Main.map.getIdZone()).getColor().equals(t.getColor())) {
				if(t.getNumero()==1) {return this.score1;}
				if(t.getNumero()==2) {return this.score2;}
				if(t.getNumero()==3) {return this.score3;}
				if(t.getNumero()==4) {return this.score4;}
			}
		}
		return 0;
	}

	// MÉTHODES //

	public Image affiche() {


		for(Team t : Main.teams) {
			if(t.getNumero() == 1) {this.score1 = t.getPoints();}
			if(t.getNumero() == 2) {this.score2 = t.getPoints();}
			if(t.getNumero() == 3) {this.score3 = t.getPoints();}
			if(t.getNumero() == 4) {this.score4 = t.getPoints();}
		}

		this.scoremax = Math.max(Math.max(score1, score2), Math.max(score3, score4));
		if(this.scoremax >= Main.SCORE_MAX) {Main.map.gameover();}

		// -------------- MODE 1 ---------------- //
		if(Main.gamemode == 1) {

			if (score1 == score2  && score1 == scoremax || score1 == score3  && score1 == scoremax|| score1 == score4  && score1 == scoremax|| score2 == score3  && score2 == scoremax|| score2 == score4  && score2 == scoremax|| score3 == score4 && score3 == scoremax) {
				this.contested = true;
				return this.imgContested;
			}else {
				this.contested = false;
				if(score1 == scoremax) {
					return this.imgScore1;
				}
				if(score2 == scoremax) {
					return this.imgScore2;
				}
				if(this.score3 == scoremax) {
					return this.imgScore3;
				}
			}
			return this.imgScore4;
		}

		// -------------------- MODE 2 ------------------------- //
		if(Main.gamemode == 2) {
			for (Team t : Main.teams) {
				if(Main.map.zones.get(Main.map.getIdZone()).getColor().equals(t.getColor())) {
					this.contested = false;
					if(t.getNumero()==1) {return this.imgScore1;}
					if(t.getNumero()==2) {return this.imgScore2;}
					if(t.getNumero()==3) {return this.imgScore3;}
					if(t.getNumero()==4) {return this.imgScore4;}
				}
			}
			this.contested = true;
			return this.imgContested;
		}
		return null;
	}
}
