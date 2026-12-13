package com.karinderya.KarinderyaApi.controller;

import com.karinderya.KarinderyaApi.model.dto.DeliveryDetailRequest;
import com.karinderya.KarinderyaApi.model.entity.Meal;
import com.karinderya.KarinderyaApi.model.entity.delivery.DeliveryDetails;
import com.karinderya.KarinderyaApi.service.IMenuService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/menu")
public class MenuController {

    private IMenuService service;
    public MenuController(IMenuService service){
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<DeliveryDetailRequest> addOrder(@RequestBody DeliveryDetailRequest request){
        service.addOrder(request);
        return new ResponseEntity<>(request,HttpStatus.OK);
    }

    @GetMapping
    public ResponseEntity<Meal> getMenu(){
        return new ResponseEntity<>(new Meal(),HttpStatus.OK);
    }
}
