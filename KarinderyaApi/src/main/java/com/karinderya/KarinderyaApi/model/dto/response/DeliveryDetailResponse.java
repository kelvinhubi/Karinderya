package com.karinderya.KarinderyaApi.model.dto.response;

import java.time.LocalDateTime;
import java.util.List;

public class DeliveryDetailResponse{
    private Long userId;
    private String location;
    private LocalDateTime startTimeDelivery;
    private int deliveryStatus;
    private List<DeliveryOrderItemResponse> listOfOrders;
    private LocalDateTime timeDelivered;

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public LocalDateTime getStartTimeDelivery() {
        return startTimeDelivery;
    }

    public void setStartTimeDelivery(LocalDateTime startTimeDelivery) {
        this.startTimeDelivery = startTimeDelivery;
    }

    public int getDeliveryStatus() {
        return deliveryStatus;
    }

    public void setDeliveryStatus(int deliveryStatus) {
        this.deliveryStatus = deliveryStatus;
    }

    public List<DeliveryOrderItemResponse> getListOfOrders() {
        return listOfOrders;
    }

    public void setListOfOrders(List<DeliveryOrderItemResponse> listOfOrders) {
        this.listOfOrders = listOfOrders;
    }

    public LocalDateTime getTimeDelivered() {
        return timeDelivered;
    }

    public void setTimeDelivered(LocalDateTime timeDelivered) {
        this.timeDelivered = timeDelivered;
    }
}
