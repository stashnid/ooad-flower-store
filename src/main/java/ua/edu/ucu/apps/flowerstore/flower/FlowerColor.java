package ua.edu.ucu.apps.flowerstore.flower;

/**
 * Flower colours. Each colour knows its hex code and toString() returns it.
 *
 * <p>An enum is better than a String field with a setter: only the listed colours can exist, so a
 * typo such as "rde" or a nonsense value like "" or null cannot get into a Flower.
 */
public enum FlowerColor {
    RED("#FF0000"),
    BLUE("#0000FF"),
    WHITE("#FFFFFF"),
    YELLOW("#FFFF00");

    private final String hex;

    FlowerColor(String hex) {
        this.hex = hex;
    }

    @Override
    public String toString() {
        return hex;
    }
}
