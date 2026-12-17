package com.karinderya.KarinderyaApi.model.dto.response;

import java.math.BigDecimal;

public class DeliveryOrderItemResponse {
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
