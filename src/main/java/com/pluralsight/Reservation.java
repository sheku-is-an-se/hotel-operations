package com.pluralsight;

public class Reservation {
    private String roomType;
    private int numOfNights;
    private boolean isWeekend;

    public Reservation(String roomType, int numOfNights, boolean isWeekend) {
        this.roomType = roomType;
        this.numOfNights = numOfNights;
    }

    public String getRoomType() {
        return this.roomType;
    }

    private void setRoomType(String roomType) {
        this.roomType = roomType;
    }

    public double getPrice() {
        double price = 0.0;
        if (roomType.equalsIgnoreCase("king") && !isWeekend) {
            price = 139.00;
        } else if (roomType.equalsIgnoreCase("king") && isWeekend) {
            price = 139.00 * 1.1;

        }

        if (roomType.equalsIgnoreCase("double") && !isWeekend) {
            price = 124.00;
        } else if (roomType.equalsIgnoreCase("double") && isWeekend) {
            price = 124.00 * 1.1;

        }
        return price;


    }


    public int getNumberOfNights() {
        return this.numOfNights;
    }

    private void setNumberOfNights(int numberOfNights) {
        this.numOfNights = numberOfNights;
    }

    private boolean isWeekend() {
        return isWeekend;
    }

    private void setIsWeekend(boolean isWeekend) {
        this.isWeekend = isWeekend;
    }

    public double getReservationTotal() {
        return getNumberOfNights() * getPrice();
    }

}
