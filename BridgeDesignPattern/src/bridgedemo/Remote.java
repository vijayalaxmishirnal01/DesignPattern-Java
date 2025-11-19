package bridgedemo;

public abstract class Remote {
    protected Device device;  // bridge to implementor

    public Remote(Device device) {
        this.device = device;
    }

    abstract void on();
    abstract void off();
}
