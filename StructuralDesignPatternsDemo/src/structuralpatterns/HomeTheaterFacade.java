package structuralpatterns;

public class HomeTheaterFacade {

    private DVDPlayer dvd;
    private SoundSystem sound;
    private Projector projector;

    public HomeTheaterFacade() {
        dvd = new DVDPlayer();
        sound = new SoundSystem();
        projector = new Projector();
    }

    public void watchMovie() {
        System.out.println("Starting Home Theater...");
        dvd.on();
        sound.on();
        projector.on();
        dvd.play();
    }
}

