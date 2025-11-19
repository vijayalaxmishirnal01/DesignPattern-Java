package bridgedemo;

public class BridgeDemo {
    public static void main(String[] args) {
        // Using TV with BasicRemote
        Device tv = new TV();
        Remote tvRemote = new BasicRemote(tv);
        tvRemote.on();
        tvRemote.off();

        // Using Radio with BasicRemote
        Device radio = new Radio();
        Remote radioRemote = new BasicRemote(radio);
        radioRemote.on();
        radioRemote.off();
    }
}

