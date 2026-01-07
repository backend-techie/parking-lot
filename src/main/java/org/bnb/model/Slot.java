package org.bnb.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import org.bnb.constants.SlotStatus;
import org.bnb.constants.VehicleType;

@Data
@AllArgsConstructor
public class Slot {

    private final Long slotId;
    private final VehicleType allowedType;
    private SlotStatus status;

    public Boolean bookSlot() {
        if(status.equals(SlotStatus.OCCUPIED)) return Boolean.FALSE;
        status = SlotStatus.OCCUPIED;
        return Boolean.TRUE;
    }

    public void unbookSlot() {
        status = SlotStatus.AVAILABLE;
    }

    public Boolean isAvailable() {
        return status.equals(SlotStatus.AVAILABLE);
    }

}
