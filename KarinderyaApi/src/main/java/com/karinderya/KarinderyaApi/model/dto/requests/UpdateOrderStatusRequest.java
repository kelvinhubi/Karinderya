package com.karinderya.KarinderyaApi.model.dto.requests;

public class UpdateOrderStatusRequest {

    private int deliveryStatus;

    public int getDeliveryStatus() {
        return deliveryStatus;
    }

    public void setDeliveryStatus(int deliveryStatus) {
        this.deliveryStatus = deliveryStatus;
    }

}
