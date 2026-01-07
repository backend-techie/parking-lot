package org.bnb.exception;

public class SlotNotFound extends Exception{

    public SlotNotFound(String vehicleType) {
        super("Slot not found for vehicle type " +  vehicleType);
    }

}
