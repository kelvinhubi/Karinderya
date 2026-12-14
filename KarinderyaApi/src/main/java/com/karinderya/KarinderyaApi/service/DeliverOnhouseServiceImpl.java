package com.karinderya.KarinderyaApi.service;

import com.karinderya.KarinderyaApi.model.dto.DeliveryDetailRequest;
import com.karinderya.KarinderyaApi.model.dto.DeliveryOrderItemRequest;
import com.karinderya.KarinderyaApi.model.entity.delivery.DeliveryDetails;
import com.karinderya.KarinderyaApi.model.entity.delivery.DeliveryOrderItem;
import com.karinderya.KarinderyaApi.repository.MenuRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;


@Service("primary")
public class DeliverOnhouseServiceImpl implements DeliveryService {

    private final MenuRepository repository;

    public DeliverOnhouseServiceImpl(MenuRepository repository){
        this.repository = repository;
    }

    public void addOrder(DeliveryDetailRequest request){
        DeliveryDetails order = new DeliveryDetails();
        order.setUserId(request.getUserId());
        order.setDeliveryStatus(request.getDeliveryStatus());
        List<DeliveryOrderItem> items = new ArrayList<>();
        for(DeliveryOrderItemRequest req : request.getListOfOrders()){
            DeliveryOrderItem item = new DeliveryOrderItem();
            item.setMealName(req.getMealName());
            item.setPrice(req.getPrice());
            items.add(item);
        }
        order.setListOfOrders(items);
        order.setLocation(request.getLocation());
        order.setStartTimeDelivery(request.getStartTimeDelivery());
        order.setTimeDelivered(request.getTimeDelivered());
        repository.save(order);
    }
}
