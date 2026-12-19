package shootergame.jeu;

public class Chrono implements Runnable {

	/** Un tick = un paintComponent. ~14,5 ms, soit 10 % plus rapide que les 16 ms d'origine. */
	private static final long TICK_NS = 14_545_455L;

	@Override
	public void run() {
		tickWhile(9, () -> {
			try {
				Main.map.repaint();
			} catch (NullPointerException e) {}
		});

		tickWhile(5, () -> {
			try {
				Main.menufin.repaint();
			} catch (NullPointerException e) {}
		});

		tickWhile(4, () -> Main.menu4.repaint());
		tickWhile(3, () -> Main.menu3.repaint());
		tickWhile(2, () -> Main.menu2.repaint());
		tickWhile(1, () -> Main.menu1.repaint());
	}

	private void tickWhile(int interfaceId, Runnable paint) {
		long next = System.nanoTime();
		while (Main.Interface == interfaceId) {
			paint.run();
			next += TICK_NS;
			long wait = next - System.nanoTime();
			if (wait > 0) {
				try {
					Thread.sleep(wait / 1_000_000L, (int) (wait % 1_000_000L));
				} catch (InterruptedException e) {
					Thread.currentThread().interrupt();
					return;
				}
			} else {
				next = System.nanoTime();
			}
		}
	}

}
