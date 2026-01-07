package org.bnb.model;

import lombok.Data;
import lombok.NoArgsConstructor;
import org.bnb.constants.VehicleType;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

@Data
public class Floor {

    private final Integer floorNo;
    private Map<VehicleType, ArrayList<Long>> parkingSlots;

    public Floor(Integer floorNo) {
        this.floorNo =floorNo;
        this.parkingSlots = new HashMap();
    }

}
