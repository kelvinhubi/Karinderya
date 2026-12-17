package com.karinderya.KarinderyaApi.model.dto.requests;

import java.math.BigDecimal;

public class DeliveryOrderItemRequest {
    private String mealName;
    private BigDecimal price;

    public String getMealName() {
        return mealName;
    }

    public void setMealName(String mealName) {
        this.mealName = mealName;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }
}
