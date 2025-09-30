package com.ElevatorSystem.Model;

interface ElevatorObserver {
    void onElevetorStateChange(Elevator elevator, ElevatorState state);
    void onElevatorFloorChange(Elevator elevator, int floor);
}
