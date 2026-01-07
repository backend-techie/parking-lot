package org.bnb.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import org.bnb.constants.VehicleType;

@Data
@AllArgsConstructor
public class Vehicle {

    private final String registrationNumber;
    private final VehicleType type;

}
