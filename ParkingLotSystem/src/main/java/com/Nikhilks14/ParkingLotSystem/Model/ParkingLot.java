package com.Nikhilks14.ParkingLotSystem.Model;

import com.Nikhilks14.ParkingLotSystem.Exception.InvalidSlotException;
import com.Nikhilks14.ParkingLotSystem.Exception.ParkingLotException;
import com.Nikhilks14.ParkingLotSystem.Exception.SlotAlreadyOccupiedException;

import java.util.HashMap;
import java.util.Map;

public class ParkingLot {
    private static int MAX_Capacity = 100000;
    private int capacity;
    private Map<Integer,Slot> slots;

    public int getCapacity() {
        return capacity;
    }

    public Map<Integer, Slot> getSlots() {
        return slots;
    }

    public ParkingLot(final int capacity) {
        if (capacity > MAX_Capacity || capacity <=0){
            throw new ParkingLotException("Invalid capacity given for parking lot.");
        }
        this.capacity = capacity;
        this.slots = new HashMap<>();
    }

    private Slot getSlot(final Integer slotNumber){
        if(slotNumber > getCapacity() || slotNumber <=0){
            throw new InvalidSlotException();
        }
        final Map<Integer, Slot> allSlots = getSlots();
        if (!allSlots.containsKey(slotNumber)) {
            allSlots.put(slotNumber, new Slot(slotNumber));
        }
        return allSlots.get(slotNumber);
    }

    public Slot park(final Car car, final Integer slotNumber) {
        final Slot slot = getSlot(slotNumber);
        if (!slot.isSlotFree()) {
            throw new SlotAlreadyOccupiedException();
        }
        slot.assignCar(car);
        return slot;
    }

    public Slot makeSlotFree(final Integer slotNumber) {
        final Slot slot = getSlot(slotNumber);
        slot.unassignCar();
        return slot;
    }
}
