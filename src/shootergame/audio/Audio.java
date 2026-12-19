package shootergame.audio;

import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.LineEvent;

import shootergame.jeu.Main;

public class Audio {
	private Clip clip;

	public Audio(String son) {
		try {
			String str = "/audio/";
			AudioInputStream audio = AudioSystem.getAudioInputStream(getClass().getResource(str + son + ".wav"));
			this.clip = AudioSystem.getClip();
			this.clip.open(audio);
			audio.close();
			this.clip.addLineListener(event -> {
				if (event.getType() == LineEvent.Type.STOP) {
					clip.close();
				}
			});



		} catch (Exception e){}
	}

	// GETTERS //
	public Clip getClip() {return this.clip;}

	public void play() {
		if (clip != null) {
			clip.start();
		}
	}

	public void stop() {
		if (clip != null) {
			clip.stop();
		}
	}

	public static void playSound(String son) {

		if(!Main.mute) {
			Audio S = new Audio(son);
			S.play();
		}
	}

}
