// 12. Interface - 100% abstraction contract ('implements')
public class P12_Interface {
    public static void main(String[] args) {
        Playable instrument = new Guitar();
        instrument.play();
    }
}

interface Playable {
    void play(); // Abstract method (no body)
}

class Guitar implements Playable {
    public void play() {
        System.out.println("Guitar playing: Strumming tunes 🎸");
    }
}
