package com.pluralsight;

public class Room {
    private int numberOfBeds;
    private double price;
    private boolean occupied;
    private boolean dirty;

    public Room(int numberOfBeds, double price) {
        this.numberOfBeds = numberOfBeds;
        this.price = price;
        this.occupied = false;
        this.dirty = false;
    }

    public int getNumberOfBeds() { return this.numberOfBeds; }
    public double getPrice()     { return this.price; }
    public boolean isOccupied()  { return this.occupied; }
    public boolean isDirty()     { return this.dirty; }

    // Derived getter — available only if clean AND not occupied
    public boolean isAvailable() { return !this.occupied && !this.dirty; }

    public void checkIn() {
        this.occupied = true;
        this.dirty = true;
    }

    public void checkout() {
        this.occupied = false;
        // stays dirty until cleanroom() is called
    }

    public void cleanroom() {
        this.dirty = false;
    }
}