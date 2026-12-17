package com.karinderya.KarinderyaApi.repository;

import com.karinderya.KarinderyaApi.model.entity.delivery.DeliveryDetails;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MenuRepository extends JpaRepository<DeliveryDetails,Long> {
}
