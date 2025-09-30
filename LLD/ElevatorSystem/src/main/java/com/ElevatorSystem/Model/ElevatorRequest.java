package com.ElevatorSystem.Model;

public class ElevatorRequest implements ElevatorCommand{

    private int elevatorId;
    private int floor;
    private Direction requestDirection;
    private ElevatorController controller;
    private boolean isInternalRequest;

    public ElevatorRequest(int elevatorId, int floor, Direction requestDirection, ElevatorController controller, boolean isInternalRequest) {
        this.elevatorId = elevatorId;
        this.floor = floor;
        this.requestDirection = requestDirection;
        this.controller = controller;
        this.isInternalRequest = isInternalRequest;
    }

    @Override
    public void execute() {
        if (isInternalRequest)
            controller.requestFloor(elevatorId, floor);
        else
            controller.requestElevator(elevatorId, floor, direction);
    }

    public int getFloor() {
        return floor;
    }

    public Direction getRequestDirection() {
        return requestDirection;
    }

}
