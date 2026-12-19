package shootergame.jeu;

public class Spawn extends Coordinate {

	private int stage;

	public Spawn(int x, int y, int stage) {
		super(x, y);

		this.stage = stage;
	}

	public int getStage() {return this.stage;}

}
