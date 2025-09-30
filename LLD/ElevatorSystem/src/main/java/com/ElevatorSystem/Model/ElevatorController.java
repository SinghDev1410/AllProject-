package com.ElevatorSystem.Model;

import java.util.ArrayList;
import java.util.List;

public class ElevatorController {
    private List<Elevator> elevators;
    private List<Floor> floors;
    private SchedulingStrategy schedulingStrategy;
    private int currentElevatorsId;

    public ElevatorController(int numberOfElevators, int numberOfFloors) {
        this.elevators = new ArrayList<>();
        this.floors = new ArrayList<>();
        this.schedulingStrategy = new ScanSchedulingStrategy();

        for(int i=1; i<=numberOfElevators; i++){
            elevators.add(new Elevator(i));
        }
        for (int i=1; i<=numberOfFloors; i++){
            floors.add(new Floor(i));
        }
    }

    // Set the scheduling strategy dynamically
    public void setSchedulingStrategy(SchedulingStrategy strategy){
        this.schedulingStrategy = strategy;
    }

    // Handle external elevator requests from a specific floor
    public  void requestElevator(int elevatorId, int floorNumber, Direction direction){
        System.out.println("External request: Floor " + floorNumber + ", Direction " + direction);

        // Find the elevator by its ID
        Elevator selectedElevator = getElevatorById(elevatorId);
        if(selectedElevator != null){
            // Add the request to the selected elevator
            selectedElevator.addRequest(new ElevatorRequest(elevatorId, floorNumber, false, direction));
            System.out.println("Assigned elevator " + selectedElevator.getId() + " to floor " + floorNumber);
        } else {
            // If no suitable elevator is found
            System.out.println("No elevator available for floor " + floorNumber);
        }
    }

    // Handle internal elevator requests to a specific floor
    public void requsetFloor(int elevatorId, int floorNumber){

        // Find the elevator by its ID
        Elevator elevator = getElevatorById(elevatorId);
        System.out.println("Internal request: Elevator " + elevator.getId() + " to floor " + floorNumber);

        Direction direction = floorNumber > elevator.getCurrentFloor() ? Direction.UP : Direction.DOWN;

        elevator.addRequest(new ElevatorRequest(elevatorId, floorNumber, true, direction));
    }

    private Elevator getElevatorById(int elevatorId){
        for (Elevator elevator : elevators){
            if(elevator.getId() == elevatorId) return elevator;
        }
        return null;
    }

    public void step(){
        for (Elevator elevator : elevators){
            if(!elevator.getRequestsQueue().isEmpty()){
                int nextStop = schedulingStrategy.getNextStop(elevator);

                if(elevator.getCurrentFloor() != nextStop){
                    elevator.moveToNextStop(nextStop);
                }
            }
        }
    }

    public List<Elevator> getElevators(){
        return  elevators;
    }

    public List<Floor> getFloors(){
        return floors;
    }

    public void setCurrentElevator(int elevatorId){
        this.currentElevatorsId = elevatorId;
    }

}
