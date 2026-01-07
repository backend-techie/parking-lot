package org.bnb.Strategy;

import org.bnb.constants.VehicleType;
import org.bnb.exception.SlotNotFound;
import org.bnb.model.Vehicle;

public interface AllotmentStrategy {

    Long findAndPark(VehicleType type) throws SlotNotFound;

    void unPark(Long slotId);

}
