package shootergame.armes;

import shootergame.personnages.Shooter;

public class Minigun extends Arme {

	public Minigun(Shooter shooter) {
		super("Minigun", shooter);
		super.recharge = 1000;
	}

	@Override
	public int getX() {
		if(this.shooter.isVersDroite()) {return this.shooter.getX()-5;}
		else {return this.shooter.getX() - 31;}
	}

	@Override
	public int getY() {return this.shooter.getY() + 2;}

	@Override
	public void shoot() {

	}

	@Override
	public Arme copy() {
		// TODO Auto-generated method stub
		return null;
	}

}
