package com.karinderya.KarinderyaApi.service;

import com.karinderya.KarinderyaApi.model.dto.DeliveryDetailRequest;

public interface DeliveryService {

    void addOrder(DeliveryDetailRequest request);
}
