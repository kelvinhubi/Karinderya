package com.karinderya.KarinderyaApi.service;

import com.karinderya.KarinderyaApi.model.dto.requests.DeliveryDetailRequest;
import com.karinderya.KarinderyaApi.model.dto.requests.UpdateOrderStatusRequest;
import com.karinderya.KarinderyaApi.model.dto.response.DeliveryDetailResponse;

import java.util.List;

public interface DeliveryService {

    void addOrder(DeliveryDetailRequest request);

    List<DeliveryDetailResponse> getOrders();

    void updateOrderStatus(UpdateOrderStatusRequest req, Long id);
}
