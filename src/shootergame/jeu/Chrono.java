package shootergame.jeu;

public class Chrono implements Runnable {

	private final int PAUSE = 3; // tps d'attente entre 2 tours de boucle

	@Override
	public void run() {
		// JEU //
		while(Main.Interface == 9) {

			try {
				Main.map.repaint(); // On repaint continuellement tous les 3 ticks en appelant la méthode paintComponent
			}catch(NullPointerException e) {}

			try {
				Thread.sleep(PAUSE);
			} catch (InterruptedException e) {}

		}

		// MENU FIN //

		while(Main.Interface == 5) {
			try {
				Main.menufin.repaint();
			}catch(NullPointerException e) {}

			try {
				Thread.sleep(PAUSE);
			} catch (InterruptedException e) {}
		}

		// MENU 4 //
		while(Main.Interface == 4) {
			Main.menu4.repaint();

			try {
				Thread.sleep(PAUSE);
			} catch (InterruptedException e) {}
		}

		// MENU 3 //
		while(Main.Interface == 3) {

			Main.menu3.repaint();
			try {
				Thread.sleep(PAUSE);
			} catch (InterruptedException e) {}
		}

		// MENU 2 //
		while(Main.Interface == 2) {

			Main.menu2.repaint();
			try {
				Thread.sleep(PAUSE);
			} catch (InterruptedException e) {}
		}

		// MENU 1 //
		while(Main.Interface == 1) {
			Main.menu1.repaint();

			try {
				Thread.sleep(PAUSE);
			} catch (InterruptedException e) {}
		}


	}

}
