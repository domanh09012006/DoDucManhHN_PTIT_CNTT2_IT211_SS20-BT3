package com.attraction.session20_bai03.repository;

import com.attraction.session20_bai03.entity.AppUser;
import com.attraction.session20_bai03.entity.PurchaseOrder;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PurchaseOrderRepository
        extends JpaRepository<PurchaseOrder, Long> {

    List<PurchaseOrder> findByUser(AppUser user);
}