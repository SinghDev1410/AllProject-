package com.ElevatorSystem.Model;

interface SchedulingStrategy {
    int getNextStop(Elevator elevator);
}
