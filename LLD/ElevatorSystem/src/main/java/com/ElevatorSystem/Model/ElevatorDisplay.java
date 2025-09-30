package com.ElevatorSystem.Model;

public class ElevatorDisplay implements ElevatorObserver{
    @Override
    public void onElevetorStateChange(Elevator elevator, ElevatorState state) {
        System.out.println("Elevator " + elevator.getId() + " state changed to " + state );
    }

    @Override
    public void onElevatorFloorChange(Elevator elevator, int floor) {
        System.out.println("Elevator " + elevator.getId() + "moved to floor " + floor);
    }
}
