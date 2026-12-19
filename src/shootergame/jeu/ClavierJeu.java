package shootergame.jeu;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

public class ClavierJeu implements KeyListener{

	private boolean Shooter1Droite;
	private boolean Shooter1Gauche;
	private boolean Shooter2Droite;
	private boolean Shooter2Gauche;
	private boolean Shooter3Droite;
	private boolean Shooter3Gauche;
	private boolean Shooter4Droite;
	private boolean Shooter4Gauche;
	@Override
	public void keyPressed(KeyEvent e) { // Détecte toutes les touches pressées
		if(Main.map.getVhs().Stop()&& !Main.map.isOver()) {
		// ------------------------- SHOOTER 1 ---------------------------\\
		if(e.getKeyCode() == KeyEvent.VK_V) {Main.mute();}
		if(e.getKeyCode() == KeyEvent.VK_RIGHT || this.Shooter1Droite){ // VK_RIGHT → flèche de droite
			this.Shooter1Droite = true;
			Main.map.shooter1.setDxTamp(4 + Main.map.shooter1.getSpeedBuff()); 		// on ajoute 4 à son déplacement
			Main.map.shooter1.setMarche(true);
			Main.map.shooter1.setVersDroite(true);
		}
		if(e.getKeyCode() == KeyEvent.VK_LEFT || this.Shooter1Gauche){ // VK_LEFT → flèche de gauche
			this.Shooter1Gauche = true;
			Main.map.shooter1.setDxTamp(-4 - Main.map.shooter1.getSpeedBuff());
			Main.map.shooter1.setMarche(true);
			Main.map.shooter1.setVersDroite(false);
		}

		// Saut
		if(e.getKeyCode() == KeyEvent.VK_UP) {
			if(!Main.map.shooter1.isSaut()) {
				Main.map.shooter1.setSaut(true);
			}else if (Main.map.shooter1.hasJumpBuff() && !Main.map.shooter1.isDoubleSaut()) {
				Main.map.shooter1.setDoubleSaut(true);
				Main.map.shooter1.setCompteurSaut(0);
			}

		}


		// Tir
		if(e.getKeyCode() == KeyEvent.VK_DOWN) {Main.map.shooter1.setShoot(true);}
		// ---------------------------------------------------------------\\

		// ------------------------- SHOOTER 2 ---------------------------\\
		if(e.getKeyCode() == KeyEvent.VK_D || this.Shooter2Droite){ // VK_RIGHT → flèche de droite
			this.Shooter2Droite = true;
			Main.map.shooter2.setDxTamp(4 + Main.map.shooter2.getSpeedBuff()); 		// on ajoute 4 à son déplacement
			Main.map.shooter2.setMarche(true);
			Main.map.shooter2.setVersDroite(true);
		}
		if(e.getKeyCode() == KeyEvent.VK_Q || this.Shooter2Gauche){ // VK_LEFT → flèche de gauche
			this.Shooter2Gauche = true;
			Main.map.shooter2.setDxTamp(-4 - Main.map.shooter2.getSpeedBuff());
			Main.map.shooter2.setMarche(true);
			Main.map.shooter2.setVersDroite(false);
		}

		// Saut
		if(e.getKeyCode() == KeyEvent.VK_Z) {
			if(!Main.map.shooter2.isSaut()) {
				Main.map.shooter2.setSaut(true);

			} else if (Main.map.shooter2.hasJumpBuff() && !Main.map.shooter2.isDoubleSaut()) {
				Main.map.shooter2.setDoubleSaut(true);
				Main.map.shooter2.setCompteurSaut(0);
			}
		}

		// Tir
		if(e.getKeyCode() == KeyEvent.VK_S) {Main.map.shooter2.setShoot(true);}
		// ---------------------------------------------------------------\\

		// ------------------------- SHOOTER 3 ---------------------------\\
		if(Main.map.shooter3 != null) {
			if(e.getKeyCode() == KeyEvent.VK_L || this.Shooter3Droite){ // VK_RIGHT → flèche de droite
				this.Shooter3Droite = true;
				Main.map.shooter3.setDxTamp(4 + Main.map.shooter3.getSpeedBuff()); 		// on ajoute 4 à son déplacement
				Main.map.shooter3.setMarche(true);
				Main.map.shooter3.setVersDroite(true);
			}
			if(e.getKeyCode() == KeyEvent.VK_J || this.Shooter3Gauche){ // VK_LEFT → flèche de gauche
				this.Shooter3Gauche = true;
				Main.map.shooter3.setDxTamp(-4 - Main.map.shooter3.getSpeedBuff());
				Main.map.shooter3.setMarche(true);
				Main.map.shooter3.setVersDroite(false);
			}

			// Saut
			if(e.getKeyCode() == KeyEvent.VK_I) {
				if(!Main.map.shooter3.isSaut()) {
					Main.map.shooter3.setSaut(true);
				}else if (Main.map.shooter3.hasJumpBuff() && !Main.map.shooter3.isDoubleSaut()) {
					Main.map.shooter3.setDoubleSaut(true);
					Main.map.shooter3.setCompteurSaut(0);
				}
			}

			// Tir
			if(e.getKeyCode() == KeyEvent.VK_K) {Main.map.shooter3.setShoot(true);}
		}
		// ---------------------------------------------------------------\\

		// ------------------------- SHOOTER 4 ---------------------------\\
		if(Main.map.shooter4 != null) {
			if(e.getKeyCode() == KeyEvent.VK_NUMPAD6 || this.Shooter4Droite){ // VK_RIGHT → flèche de droite
				this.Shooter4Droite = true;
				Main.map.shooter4.setDxTamp(4 + Main.map.shooter4.getSpeedBuff()); 		// on ajoute 4 à son déplacement
				Main.map.shooter4.setMarche(true);
				Main.map.shooter4.setVersDroite(true);
			}
			if(e.getKeyCode() == KeyEvent.VK_NUMPAD4 || this.Shooter4Gauche){ // VK_LEFT → flèche de gauche
				this.Shooter4Gauche = true;
				Main.map.shooter4.setDxTamp(-4 - Main.map.shooter4.getSpeedBuff());
				Main.map.shooter4.setMarche(true);
				Main.map.shooter4.setVersDroite(false);
			}

			// Saut
			if(e.getKeyCode() == KeyEvent.VK_NUMPAD8) {
				if(!Main.map.shooter4.isSaut()) {
					Main.map.shooter4.setSaut(true);
				}else if (Main.map.shooter4.hasJumpBuff() && !Main.map.shooter4.isDoubleSaut()) {
					Main.map.shooter4.setDoubleSaut(true);
					Main.map.shooter4.setCompteurSaut(0);
				}
			}

			// Tir
			if(e.getKeyCode() == KeyEvent.VK_NUMPAD5) {Main.map.shooter4.setShoot(true);}
		// ---------------------------------------------------------------\\
		}
		}
	}

	@Override
	public void keyReleased(KeyEvent e) {

		// ------------------------------ SHOOTER 1 ------------------------- //
		if(e.getKeyCode() == KeyEvent.VK_RIGHT) {
			this.Shooter1Droite = false;
			if(this.Shooter1Gauche) {
				Main.map.shooter1.setDxTamp(-4 - Main.map.shooter1.getSpeedBuff());
				Main.map.shooter1.setMarche(true);
				Main.map.shooter1.setVersDroite(false);
			}else {
				Main.map.shooter1.setDxTamp(0);
				Main.map.shooter1.setMarche(false);
			}
		}
		if(e.getKeyCode() == KeyEvent.VK_LEFT) {
			this.Shooter1Gauche = false;
			if(this.Shooter1Droite) {
				Main.map.shooter1.setDxTamp(4 + Main.map.shooter1.getSpeedBuff());
				Main.map.shooter1.setMarche(true);
				Main.map.shooter1.setVersDroite(true);
			}else {
				Main.map.shooter1.setDxTamp(0);
				Main.map.shooter1.setMarche(false);
			}
		}

		if(e.getKeyCode() == KeyEvent.VK_UP) {
			if (Main.map.shooter1.getCompteurSaut() > 0 && Main.map.shooter1.getCompteurSaut() < 15) {
				Main.map.shooter1.setCompteurSaut(Main.map.shooter1.getHauteurSaut()/2);
			}
		}

		if(e.getKeyCode() == KeyEvent.VK_DOWN) {
			Main.map.shooter1.setShoot(false);
			if(Main.map.shooter1.getArme().surchauffe()) {
				Main.map.shooter1.getArme().setSurchauffe(0);
			}
		}
		// ---------------------------------------------------------------- //

		// ------------------------------ SHOOTER 2 ------------------------- //
		if(e.getKeyCode() == KeyEvent.VK_D) {
			this.Shooter2Droite = false;
			if(this.Shooter2Gauche) {
				Main.map.shooter2.setDxTamp(-4 - Main.map.shooter2.getSpeedBuff());
				Main.map.shooter2.setMarche(true);
				Main.map.shooter2.setVersDroite(false);
			}else {
				Main.map.shooter2.setDxTamp(0);
				Main.map.shooter2.setMarche(false);
			}
		}
		if(e.getKeyCode() == KeyEvent.VK_Q) {
			this.Shooter2Gauche = false;
			if(this.Shooter2Droite) {
				Main.map.shooter2.setDxTamp(4 + Main.map.shooter2.getSpeedBuff());
				Main.map.shooter2.setMarche(true);
				Main.map.shooter2.setVersDroite(true);
			}else {
				Main.map.shooter2.setDxTamp(0);
				Main.map.shooter2.setMarche(false);
			}
		}

		if(e.getKeyCode() == KeyEvent.VK_Z) {
			if (Main.map.shooter2.getCompteurSaut() > 0 && Main.map.shooter2.getCompteurSaut() < 15) {
				Main.map.shooter2.setCompteurSaut(Main.map.shooter2.getHauteurSaut()/2);
			}
		}

		if(e.getKeyCode() == KeyEvent.VK_S) {
			Main.map.shooter2.setShoot(false);
			if(Main.map.shooter2.getArme().surchauffe()) {
				Main.map.shooter2.getArme().setSurchauffe(0);
			}
		}
		// ---------------------------------------------------------------- //

		// ------------------------------ SHOOTER 3 ------------------------- //
		if(Main.map.shooter3 != null) {
			if(e.getKeyCode() == KeyEvent.VK_L) {
				this.Shooter3Droite = false;
				if(this.Shooter3Gauche) {
					Main.map.shooter3.setDxTamp(-4 - Main.map.shooter3.getSpeedBuff());
					Main.map.shooter3.setMarche(true);
					Main.map.shooter3.setVersDroite(false);
				}else {
					Main.map.shooter3.setDxTamp(0);
					Main.map.shooter3.setMarche(false);
				}
			}
			if(e.getKeyCode() == KeyEvent.VK_J) {
				this.Shooter3Gauche = false;
				if(this.Shooter3Droite) {
					Main.map.shooter3.setDxTamp(4 + Main.map.shooter3.getSpeedBuff());
					Main.map.shooter3.setMarche(true);
					Main.map.shooter3.setVersDroite(true);
				}else {
					Main.map.shooter3.setDxTamp(0);
					Main.map.shooter3.setMarche(false);
				}
			}
			if(e.getKeyCode() == KeyEvent.VK_I) {
				if (Main.map.shooter3.getCompteurSaut() > 0 && Main.map.shooter3.getCompteurSaut() < 15) {
					Main.map.shooter3.setCompteurSaut(Main.map.shooter3.getHauteurSaut()/2);
				}
			}

			if(e.getKeyCode() == KeyEvent.VK_K) {
				Main.map.shooter3.setShoot(false);
				if(Main.map.shooter3.getArme().surchauffe()) {
					Main.map.shooter3.getArme().setSurchauffe(0);
				}
			}
		}
		// ---------------------------------------------------------------- //

		// ------------------------------ SHOOTER 4 ------------------------- //
		if(Main.map.shooter4 != null) {
			if(e.getKeyCode() == KeyEvent.VK_NUMPAD6) {
				this.Shooter4Droite = false;
				if(this.Shooter4Gauche) {
					Main.map.shooter4.setDxTamp(-4 - Main.map.shooter4.getSpeedBuff());
					Main.map.shooter4.setMarche(true);
					Main.map.shooter4.setVersDroite(false);
				}else {
					Main.map.shooter4.setDxTamp(0);
					Main.map.shooter4.setMarche(false);
				}
			}
			if(e.getKeyCode() == KeyEvent.VK_NUMPAD4) {
				this.Shooter4Gauche = false;
				if(this.Shooter4Droite) {
					Main.map.shooter4.setDxTamp(4 + Main.map.shooter4.getSpeedBuff());
					Main.map.shooter4.setMarche(true);
					Main.map.shooter4.setVersDroite(true);
				}else {
					Main.map.shooter4.setDxTamp(0);
					Main.map.shooter4.setMarche(false);
				}
			}

			if(e.getKeyCode() == KeyEvent.VK_NUMPAD8) {
				if (Main.map.shooter4.getCompteurSaut() > 0 && Main.map.shooter4.getCompteurSaut() < 15) {
					Main.map.shooter4.setCompteurSaut(Main.map.shooter4.getHauteurSaut()/2);
				}
			}

			if(e.getKeyCode() == KeyEvent.VK_NUMPAD5) {
				Main.map.shooter4.setShoot(false);
				if(Main.map.shooter4.getArme().surchauffe()) {
					Main.map.shooter4.getArme().setSurchauffe(0);
				}
			}
		}
		// ---------------------------------------------------------------- //


	}

	@Override
	public void keyTyped(KeyEvent e) {}


}
