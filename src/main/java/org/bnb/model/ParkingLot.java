package org.bnb.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import org.bnb.constants.VehicleType;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

@Data
@AllArgsConstructor
public class ParkingLot {

    private Integer numberOfFloors;
    private Map<VehicleType, BigDecimal> pricingModel;

}
