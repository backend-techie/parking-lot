package org.bnb.Strategy;

import org.bnb.constants.VehicleType;
import org.bnb.exception.SlotNotFound;
import org.bnb.model.Vehicle;
import org.bnb.repository.ParkingLotRepo;

public class FindLowestSlot implements AllotmentStrategy{

    private ParkingLotRepo repo;

    public FindLowestSlot(ParkingLotRepo parkingLotRepo) {
        this.repo = parkingLotRepo;
    }

    @Override
    public Long findAndPark(VehicleType type) throws SlotNotFound {
        return repo.findLowestAndBook(type);
    }

    @Override
    public void unPark(Long slotId){
        repo.makeSlotAvailable(slotId);
    }
}
