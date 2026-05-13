package com.pluralsight;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Reservation reservation = new Reservation("double",3,true);
        System.out.println(reservation.getReservationTotal());
        }
    }
