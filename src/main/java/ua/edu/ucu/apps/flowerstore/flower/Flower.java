package ua.edu.ucu.apps.flowerstore.flower;

/**
 * A single flower: sepal length, colour, price and type.
 * getColor() returns the hex code ("#FF0000"); setters reject invalid values.
 */
public class Flower {
    private double sepalLength;
    private FlowerColor color;
    private double price;
    private final FlowerType flowerType;

    public Flower() {
        this(FlowerType.ROSE);
    }

    public Flower(FlowerType flowerType) {
        if (flowerType == null) {
            throw new IllegalArgumentException("flower type must not be null");
        }
        this.flowerType = flowerType;
    }

    /** Copy constructor: the copy does not share any state with the original. */
    public Flower(Flower other) {
        this.sepalLength = other.sepalLength;
        this.color = other.color;
        this.price = other.price;
        this.flowerType = other.flowerType;
    }

    public double getSepalLength() {
        return sepalLength;
    }

    public void setSepalLength(double sepalLength) {
        if (sepalLength < 0) {
            throw new IllegalArgumentException("sepal length must not be negative: " + sepalLength);
        }
        this.sepalLength = sepalLength;
    }

    /** The hex code of the colour, or null if the colour is not set yet. */
    public String getColor() {
        return color == null ? null : color.toString();
    }

    /** The colour as an enum, for code that needs to compare colours (e.g. a search). */
    public FlowerColor getColorValue() {
        return color;
    }

    public void setColor(FlowerColor color) {
        if (color == null) {
            throw new IllegalArgumentException("colour must not be null");
        }
        this.color = color;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        if (price < 0) {
            throw new IllegalArgumentException("price must not be negative: " + price);
        }
        this.price = price;
    }

    public FlowerType getFlowerType() {
        return flowerType;
    }
}
