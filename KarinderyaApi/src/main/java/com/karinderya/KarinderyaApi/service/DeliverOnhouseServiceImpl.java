package com.karinderya.KarinderyaApi.service;

import com.karinderya.KarinderyaApi.model.dto.requests.DeliveryDetailRequest;
import com.karinderya.KarinderyaApi.model.dto.requests.DeliveryOrderItemRequest;
import com.karinderya.KarinderyaApi.model.dto.requests.UpdateOrderStatusRequest;
import com.karinderya.KarinderyaApi.model.dto.response.DeliveryDetailResponse;
import com.karinderya.KarinderyaApi.model.dto.response.DeliveryOrderItemResponse;
import com.karinderya.KarinderyaApi.model.entity.delivery.DeliveryDetails;
import com.karinderya.KarinderyaApi.model.entity.delivery.DeliveryOrderItem;
import com.karinderya.KarinderyaApi.repository.MenuRepository;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service("primary")
@Primary
public class DeliverOnhouseServiceImpl implements DeliveryService {

    private final MenuRepository repository;

    public DeliverOnhouseServiceImpl(MenuRepository repository) {
        this.repository = repository;
    }

    public void addOrder(DeliveryDetailRequest request) {
        DeliveryDetails order = new DeliveryDetails();
        order.setUserId(request.getUserId());
        order.setDeliveryStatus(request.getDeliveryStatus());
        List<DeliveryOrderItem> items = new ArrayList<>();
        for (DeliveryOrderItemRequest req : request.getListOfOrders()) {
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

    public List<DeliveryDetailResponse> getOrders() {
        List<DeliveryDetails> list = repository.findAll();
        List<DeliveryDetailResponse> responseList = new ArrayList<>();
        for (DeliveryDetails order : list) {
            List<DeliveryOrderItemResponse> orderItemsResponse = getOrderItemsResponse(order);
            DeliveryDetailResponse item = new DeliveryDetailResponse();
            item.setListOfOrders(orderItemsResponse);
            item.setDeliveryStatus(order.getDeliveryStatus());
            item.setLocation(order.getLocation());
            item.setStartTimeDelivery(order.getStartTimeDelivery());
            item.setTimeDelivered(order.getTimeDelivered());
            item.setUserId(order.getUserId());
            responseList.add(item);
        }
        return responseList;
    }

    private List<DeliveryOrderItemResponse> getOrderItemsResponse(DeliveryDetails order) {
        List<DeliveryOrderItem> orderItems = order.getListOfOrders();
        List<DeliveryOrderItemResponse> orderItemsResponse = new ArrayList<>();
        for (DeliveryOrderItem orderItem : orderItems) {
            DeliveryOrderItemResponse orderItemResponse = new DeliveryOrderItemResponse();
            orderItemResponse.setMealName(orderItem.getMealName());
            orderItemResponse.setPrice(orderItem.getPrice());
            orderItemsResponse.add(orderItemResponse);
        }
        return orderItemsResponse;
    }

    @Override
    public void updateOrderStatus(UpdateOrderStatusRequest req, Long id) {
        DeliveryDetails item = repository.findById(id).orElseThrow(
                () -> new RuntimeException("Error getting item"));

        item.setDeliveryStatus(req.getDeliveryStatus());
        repository.save(item);
    }

}
