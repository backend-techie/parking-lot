package org.bnb.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import org.bnb.constants.VehicleType;

import javax.swing.*;
import java.time.LocalDateTime;
import java.util.UUID;

@Data
public class Ticket {

    private final String id;
    private String vehicleId;
    private VehicleType vehicleType;
    private Long slotId;
    private LocalDateTime inTime;

    public Ticket(String vehicleId, VehicleType vehicleType, Long slotId, LocalDateTime time) {
        this.id = UUID.randomUUID().toString();
        this.vehicleId = vehicleId;
        this.vehicleType = vehicleType;
        this.slotId = slotId;
        this.inTime = time;
    }

}
