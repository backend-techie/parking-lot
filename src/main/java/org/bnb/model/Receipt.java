package org.bnb.model;

import lombok.Data;
import org.bnb.constants.VehicleType;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Data
public class Receipt {

    private final String id;
    private final String ticketId;
    private LocalDateTime inTime;
    private LocalDateTime outTime;
    private BigDecimal price;

    public Receipt(String ticketId, LocalDateTime inTime, LocalDateTime outTime, BigDecimal price) {
        this.id = UUID.randomUUID().toString();
        this.ticketId = ticketId;
        this.inTime = inTime;
        this.outTime = outTime;
        this.price = price;
    }

}
