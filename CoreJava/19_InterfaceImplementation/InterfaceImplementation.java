// Interface Playable
interface Playable {
    void play();
}

// Class Guitar implementing Playable
class Guitar implements Playable {
    @Override
    public void play() {
        System.out.println("Strumming the guitar: G - C - D chords!");
    }
}

// Class Piano implementing Playable
class Piano implements Playable {
    @Override
    public void play() {
        System.out.println("Playing the piano: Beautiful classical melody!");
    }
}

// Main class
public class InterfaceImplementation {
    public static void main(String[] args) {
        System.out.println("=== Interface Implementation Demonstration ===");

        // Instantiate classes
        Playable guitar = new Guitar();
        Playable piano = new Piano();

        // Call play() methods
        System.out.print("Guitar: ");
        guitar.play();

        System.out.print("Piano: ");
        piano.play();
    }
}
