package com.karinderya.KarinderyaApi.model.entity.delivery;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;


import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "tbl_deliveryDetails")
public class DeliveryDetails {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long userId;
    private String location;
    private LocalDateTime startTimeDelivery;
    private int deliveryStatus;
    @OneToMany(cascade = CascadeType.ALL)
    @JoinColumn(name = "fk_order_id", referencedColumnName = "id")
    private List<DeliveryOrderItem> listOfOrders;
    private LocalDateTime timeDelivered;

    public DeliveryDetails(){}

    public Long getId() {
        return id;
    }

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

    public LocalDateTime getTimeDelivered() {
        return timeDelivered;
    }

    public void setTimeDelivered(LocalDateTime timeDelivered) {
        this.timeDelivered = timeDelivered;
    }

    public List<DeliveryOrderItem> getListOfOrders() {
        return listOfOrders;
    }

    public void setListOfOrders(List<DeliveryOrderItem> listOfOrders) {
        this.listOfOrders = listOfOrders;
    }
}
