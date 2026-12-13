package com.karinderya.KarinderyaApi.service;

import com.karinderya.KarinderyaApi.model.dto.DeliveryDetailRequest;

public interface IMenuService {

    void addOrder(DeliveryDetailRequest request);
}
