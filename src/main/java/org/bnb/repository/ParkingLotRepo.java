package org.bnb.repository;


import org.bnb.constants.VehicleType;
import org.bnb.exception.SlotNotFound;
import org.bnb.model.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ParkingLotRepo {

    public ParkingLotRepo() {
        this.floors = new ArrayList();
        this.slots = new HashMap();
    }

    private List<Floor> floors;
    private Map<Long, Slot> slots;

    public void addFloor(Floor floor) {
        floors.add(floor);
    }

    public void addSlot(Slot slot) {
        slots.put(slot.getSlotId(), slot);
    }

    public Long findLowestAndBook(VehicleType vehicleType) throws SlotNotFound {

        for(Floor floor: floors){
            for(Long slotId: floor.getParkingSlots().get(vehicleType)){
                synchronized (this) {
                    if(slots.get(slotId).isAvailable()) {
                        if(slots.get(slotId).bookSlot()){
                            return slotId;
                        }
                    }
                }
            }
        }
        throw new SlotNotFound(vehicleType.toString());
    }

    public void makeSlotAvailable(Long slotId){
        synchronized (this) {
            slots.get(slotId).unbookSlot();
        }
    }

}
