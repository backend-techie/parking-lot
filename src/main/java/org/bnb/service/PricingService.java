package org.bnb.service;

import org.bnb.constants.VehicleType;

import java.math.BigDecimal;
import java.time.Duration;
import java.time.LocalDateTime;
import java.util.Map;

public class PricingService {

    private Map<VehicleType, BigDecimal> pricingModel;

    public PricingService(Map<VehicleType, BigDecimal> pricingModel) {
        this.pricingModel = pricingModel;
    }

    public BigDecimal calculatePrice(VehicleType type, LocalDateTime inTime, LocalDateTime outTime) {
        Long hours = (Duration.between(inTime, outTime).toMinutes() + 59) / 60;
        BigDecimal price = BigDecimal.valueOf(hours).multiply(pricingModel.get(type));
        return price;
    }

}
