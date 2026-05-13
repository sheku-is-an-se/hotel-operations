package com.pluralsight;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class RoomTest {

    @Test
    public void checkInShouldMakeRoomOccupied() {
        // arrange
        Room room = new Room(2, 124.00);
        // act
        room.checkIn();
        // assert
        assertTrue(room.isOccupied());
    }

    @Test
    public void checkInShouldMakeRoomDirty() {
        // arrange
        Room room = new Room(2, 124.00);
        // act
        room.checkIn();
        // assert
        assertTrue(room.isDirty());
    }

    @Test
    public void checkInShouldMakeRoomUnavailable() {
        // arrange
        Room room = new Room(2, 124.00);
        // act
        room.checkIn();
        // assert
        assertFalse(room.isAvailable());
    }

    @Test
    public void checkoutShouldMakeRoomNotOccupied() {
        // arrange
        Room room = new Room(2, 124.00);
        room.checkIn();
        // act
        room.checkout();
        // assert
        assertFalse(room.isOccupied());
    }

    @Test
    public void checkoutShouldLeaveRoomDirty() {
        // arrange
        Room room = new Room(2, 124.00);
        room.checkIn();
        // act
        room.checkout();
        // assert
        assertTrue(room.isDirty()); // still dirty — needs cleaning
    }

    @Test
    public void checkoutRoomShouldNotBeAvailableUntilCleaned() {
        // arrange
        Room room = new Room(2, 124.00);
        room.checkIn();
        // act
        room.checkout();
        // assert
        assertFalse(room.isAvailable());
    }

    @Test
    public void cleanroomShouldMakeRoomNotDirty() {
        // arrange
        Room room = new Room(2, 124.00);
        room.checkIn();
        room.checkout();
        // act
        room.cleanroom();
        // assert
        assertFalse(room.isDirty());
    }

    @Test
    public void cleanroomShouldMakeRoomAvailable() {
        // arrange
        Room room = new Room(2, 124.00);
        room.checkIn();
        room.checkout();
        // act
        room.cleanroom();
        // assert
        assertTrue(room.isAvailable());
    }

    @Test
    public void newRoomShouldBeAvailableByDefault() {
        // arrange & act
        Room room = new Room(2, 124.00);
        // assert
        assertTrue(room.isAvailable());
    }
}