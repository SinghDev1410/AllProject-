package com.ElevatorSystem.Model;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class Elevator {
    private int id;
    private int currentFloor;
    private Direction direction;
    private ElevatorState state;
    private List<ElevatorObserver> observers;
    private Queue<ElevatorRequest> requests;

    public Elevator(int id){
        this.id = id;
        this.currentFloor = 1;
        this.direction = Direction.IDLE;
        this.state = ElevatorState.IDLE;
        this.observers = new ArrayList<>();
        this.requests = new LinkedList<>();
    }
    // Add an observer to monitor elevator events
    public void addObserver(ElevatorObserver observer){
        observers.add(observer);
    }

    // Remove an observer
    public void removeObserver(ElevatorObserver observer){
        observers.remove(observer);
    }

    // Notify all observers about a state change
    private void notifyStateChange(ElevatorState state){
        for(ElevatorObserver observer : observers){
            observer.onElevetorStateChange(this,state);
        }
    }

    // Notify all observers about a floor change
    private void notifyFloorChange(int floor){
        for(ElevatorObserver observer : observers){
            observer.onElevatorFloorChange(this, floor);
        }
    }

    // Set a new state for the elevator and notify observers
    public void setState(ElevatorState newState){
        this.state = newState;
        notifyStateChange(newState);
    }

    // Set the direction of the elevator
    public void setDirection(Direction newDirection) {
        this.direction = newDirection;
    }

    // Add a new floor request to the queue
    public void addRequest(ElevatorRequest elevatorRequest){
        if(!requests.contains(elevatorRequest)){
            requests.add(elevatorRequest);
        }

        int requestFloor = elevatorRequest.getFloor();
        // If elevator is idle, determine direction and start moving
        if(state == ElevatorState.IDLE && !requests.isEmpty()){
            if(requestFloor > currentFloor){
                direction = Direction.UP;
            } else if (requestFloor < currentFloor) {
                direction = Direction.DOWN;
            }
            setState(ElevatorState.MOVING);
        }
    }


 // Move the elevator to the next stop as decided by the scheduling strategy
 public void moveToNextStop(int nextStop){
     // Only move if the elevator is currently in the MOVING state
     if(state != ElevatorState.MOVING) return;

     while(currentFloor != nextStop){
         // Update floor based on direction
        if(direction == Direction.UP) currentFloor++;
        else currentFloor--;

        notifyFloorChange(currentFloor);
        if(currentFloor == nextStop){
            completeArrival();
            return;
        }
     }
 }

private void completeArrival(){
    // Stop the elevator and notify observers
    setState(ElevatorState.STOPPED);


    requests.removeIf(request => request.getFloor() == currentFloor);
    if (requests.isEmpty()){
        direction = Direction.IDLE;
        setState(ElevatorState.IDLE);
    } else {
        setState(ElevatorState.MOVING);
    }
}


    public int getId() {
        return id;
    }

    public int getCurrentFloor() {
        return currentFloor;
    }

    public Direction getDirection() {
        return direction;
    }

    public ElevatorState getState() {
        return state;
    }

    public List<ElevatorRequest> getDestinationfloors() {
        return new ArrayList<>(requests);
    }

    public Queue<ElevatorRequest> getRequestsQueue() {
        return new LinkedList<>(requests);
    }


    public void setCurrentFloor(int currentFloor) {
        this.currentFloor = currentFloor;
    }

    public void setObservers(List<ElevatorObserver> observers) {
        this.observers = observers;
    }

    public void setRequests(Queue<ElevatorRequest> requests) {
        this.requests = requests;
    }
}
