package ua.edu.ucu.apps.flowerstore.user;

import java.util.ArrayList;
import java.util.List;

/**
 * An immutable user created through {@link Builder}: no setters and no public constructors, so
 * adding a field does not add constructors.
 */
public final class User {
    private final String name;
    private final int age;
    private final Gender gender;
    private final double weight;
    private final double height;
    private final List<String> occupations;

    private User(Builder b) {
        this.name = b.name;
        this.age = b.age;
        this.gender = b.gender;
        this.weight = b.weight;
        this.height = b.height;
        this.occupations = List.copyOf(b.occupations);
    }

    public static Builder builder() {
        return new Builder();
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public Gender getGender() {
        return gender;
    }

    public double getWeight() {
        return weight;
    }

    public double getHeight() {
        return height;
    }

    /** An unmodifiable list. */
    public List<String> getOccupations() {
        return occupations;
    }

    public static final class Builder {
        private String name;
        private int age;
        private Gender gender;
        private double weight;
        private double height;
        private final List<String> occupations = new ArrayList<>();

        private Builder() {
        }

        public Builder name(String name) {
            this.name = name;
            return this;
        }

        public Builder age(int age) {
            if (age < 0) {
                throw new IllegalArgumentException("age must not be negative: " + age);
            }
            this.age = age;
            return this;
        }

        public Builder gender(Gender gender) {
            this.gender = gender;
            return this;
        }

        public Builder weight(double weight) {
            if (weight < 0) {
                throw new IllegalArgumentException("weight must not be negative: " + weight);
            }
            this.weight = weight;
            return this;
        }

        public Builder height(double height) {
            if (height < 0) {
                throw new IllegalArgumentException("height must not be negative: " + height);
            }
            this.height = height;
            return this;
        }

        /** Adds one occupation (like Lombok's @Singular). */
        public Builder occupation(String occupation) {
            this.occupations.add(occupation);
            return this;
        }

        /** Checks the required fields and creates the immutable User. */
        public User build() {
            if (name == null || name.isBlank()) {
                throw new IllegalStateException("name is required");
            }
            return new User(this);
        }
    }
}
