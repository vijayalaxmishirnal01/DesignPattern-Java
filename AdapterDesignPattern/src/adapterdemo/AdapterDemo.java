package adapterdemo;

public class AdapterDemo {
    public static void main(String[] args) {

        MediaPlayer player = new MediaAdapter(new Mp4Player());
        player.play("movie.mp4");

    }
}
