package org.bnb;

import org.bnb.Strategy.FindLowestSlot;
import org.bnb.constants.SlotStatus;
import org.bnb.constants.VehicleType;
import org.bnb.exception.SlotNotFound;
import org.bnb.model.*;
import org.bnb.repository.ParkingLotRepo;
import org.bnb.service.ParkingService;
import org.bnb.service.PricingService;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class Main {
    public static void main(String[] args) throws SlotNotFound {

        Map<VehicleType, BigDecimal> pricingModel = new HashMap();
        pricingModel.put(VehicleType.BIKE, BigDecimal.valueOf(10));
        pricingModel.put(VehicleType.CAR, BigDecimal.valueOf(20));
        pricingModel.put(VehicleType.TRUCK, BigDecimal.valueOf(30));

        ParkingLot parkingLot = new ParkingLot(3, pricingModel);

        ParkingLotRepo parkingLotRepo = new ParkingLotRepo();

        Long cnt = 1L;
        for(int i=1; i<=parkingLot.getNumberOfFloors();i++) {
            Floor floor = new Floor(i);
            floor.getParkingSlots().put(VehicleType.BIKE, new ArrayList<>());
            for(int j=1; j<=1;j++) {
                Slot slot = new Slot(cnt, VehicleType.BIKE, SlotStatus.AVAILABLE);
                parkingLotRepo.addSlot(slot);
                floor.getParkingSlots().get(VehicleType.BIKE).add(slot.getSlotId());
                cnt++;
            }
            floor.getParkingSlots().put(VehicleType.CAR, new ArrayList<>());
            for(int j=1; j<=1;j++) {
                Slot slot = new Slot(cnt, VehicleType.CAR, SlotStatus.AVAILABLE);
                parkingLotRepo.addSlot(slot);
                floor.getParkingSlots().get(VehicleType.CAR).add(slot.getSlotId());
                cnt++;
            }
            floor.getParkingSlots().put(VehicleType.TRUCK, new ArrayList<>());
            for(int j=1; j<=1;j++) {
                Slot slot = new Slot(cnt, VehicleType.TRUCK, SlotStatus.AVAILABLE);
                parkingLotRepo.addSlot(slot);
                floor.getParkingSlots().get(VehicleType.TRUCK).add(slot.getSlotId());
                cnt++;
            }
            parkingLotRepo.addFloor(floor);
        }

        PricingService pricingService = new PricingService(pricingModel);

        ParkingService parkingService = new ParkingService(new FindLowestSlot(parkingLotRepo), pricingService);

        Ticket t1 = parkingService.parkVehicle(new Vehicle("A", VehicleType.BIKE));
        System.out.println(t1);
        Ticket t2 = parkingService.parkVehicle(new Vehicle("B", VehicleType.BIKE));
        System.out.println(t2);
        Ticket t3 = parkingService.parkVehicle(new Vehicle("C", VehicleType.BIKE));
        System.out.println(t3);
        try {
            Ticket t4 = parkingService.parkVehicle(new Vehicle("D", VehicleType.BIKE));
        } catch (SlotNotFound e) {
            System.out.println(e.getMessage());
        }
        Receipt r1 = parkingService.unparkVehicle(t1);
        System.out.println(r1);
        Receipt r2 = parkingService.unparkVehicle(t2);
        System.out.println(r2);
        Ticket t5 = parkingService.parkVehicle(new Vehicle("D", VehicleType.BIKE));
        System.out.println(t5);

    }
}