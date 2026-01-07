package org.bnb.service;

import org.bnb.Strategy.AllotmentStrategy;
import org.bnb.exception.SlotNotFound;
import org.bnb.model.Receipt;
import org.bnb.model.Ticket;
import org.bnb.model.Vehicle;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class ParkingService {

    private AllotmentStrategy strategy;
    private PricingService pricingService;

    public ParkingService(AllotmentStrategy strategy, PricingService pricingService) {
        this.strategy = strategy;
        this.pricingService = pricingService;
    }

    public Ticket parkVehicle(Vehicle vehicle) throws SlotNotFound {
        Long slotId = strategy.findAndPark(vehicle.getType());
        return generateTicket(vehicle, slotId);
    }

    private Ticket generateTicket (Vehicle vehicle, Long slotId) {
        return new Ticket(vehicle.getRegistrationNumber(), vehicle.getType(), slotId, LocalDateTime.now());
    }

    public Receipt unparkVehicle(Ticket ticket) {
        strategy.unPark(ticket.getSlotId());
        return generateReceipt(ticket);
    }

    private Receipt generateReceipt (Ticket ticket) {
        LocalDateTime outTime = LocalDateTime.now();
        BigDecimal price = pricingService.calculatePrice(ticket.getVehicleType(), ticket.getInTime(), outTime);
        return new Receipt(ticket.getId(), ticket.getInTime(), outTime, price);
    }
}
