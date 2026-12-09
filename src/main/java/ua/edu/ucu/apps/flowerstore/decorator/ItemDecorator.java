package ua.edu.ucu.apps.flowerstore.decorator;

import ua.edu.ucu.apps.flowerstore.store.Item;

/**
 * Base decorator: keeps the wrapped item and forwards to it. A concrete decorator only says what it
 * adds: {@link #surcharge()} to the price and {@link #label()} to the description.
 */
public abstract class ItemDecorator implements Item {
    private final Item item;

    protected ItemDecorator(Item item) {
        if (item == null) {
            throw new IllegalArgumentException("item must not be null");
        }
        this.item = item;
    }

    /** How much this decoration adds to the price. */
    protected abstract double surcharge();

    /** The text this decoration adds to the description, e.g. "with a ribbon". */
    protected abstract String label();

    @Override
    public final double getPrice() {
        return item.getPrice() + surcharge();
    }

    @Override
    public final String getDescription() {
        return item.getDescription() + ", " + label();
    }
}
