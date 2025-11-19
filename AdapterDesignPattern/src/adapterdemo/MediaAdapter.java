package adapterdemo;

public class MediaAdapter implements MediaPlayer {

    private Mp4Player mp4Player;

    public MediaAdapter(Mp4Player mp4Player) {
        this.mp4Player = mp4Player;
    }

    @Override
    public void play(String fileName) {
        mp4Player.playMp4(fileName);
    }
}
