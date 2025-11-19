package bridgedemo;

public class BasicRemote extends Remote {

    public BasicRemote(Device device) {
        super(device);
    }

    @Override
    void on() {
        device.turnOn();
    }

    @Override
    void off() {
        device.turnOff();
    }
}

