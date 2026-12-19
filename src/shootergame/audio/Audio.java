package shootergame.audio;

import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;

import shootergame.jeu.Main;

public class Audio {
	private Clip clip;

	public Audio(String son) {
		try {
			String str = "/audio/";
			AudioInputStream audio = AudioSystem.getAudioInputStream(getClass().getResource(str + son + ".wav "));
			this.clip = AudioSystem.getClip();
			this.clip.open(audio);



		} catch (Exception e){}
	}

	// GETTERS //
	public Clip getClip() {return this.clip;}

	public void play() {clip.start();}
	public void stop() {clip.stop();}

	public static void playSound(String son) {

		if(!Main.mute) {
			Audio S = new Audio(son);
			S.play();
		}
	}

}
