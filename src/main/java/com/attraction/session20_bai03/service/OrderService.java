package com.attraction.session20_bai03.service;

import com.attraction.session20_bai03.dto.OrderSummaryDTO;
import com.attraction.session20_bai03.entity.*;
import com.attraction.session20_bai03.repository.AppUserRepository;
import com.attraction.session20_bai03.repository.PurchaseOrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final PurchaseOrderRepository orderRepository;
    private final AppUserRepository userRepository;

    public OrderSummaryDTO getMySummary() {

        String username =
                SecurityContextHolder
                        .getContext()
                        .getAuthentication()
                        .getName();

        AppUser user =
                userRepository
                        .findByUsername(username)
                        .orElseThrow();

        List<PurchaseOrder> completedOrders =
                orderRepository
                        .findByUser(user)
                        .stream()
                        .filter(order ->
                                order.getStatus()
                                        == OrderStatus.COMPLETED
                        )
                        .toList();

        double totalSpent =
                completedOrders
                        .stream()
                        .flatMap(order ->
                                order.getItems().stream()
                        )
                        .mapToDouble(item ->
                                item.getQuantity()
                                        * item.getUnitPrice()
                        )
                        .sum();

        List<String> purchasedItems =
                completedOrders
                        .stream()
                        .flatMap(order ->
                                order.getItems().stream()
                        )
                        .map(item ->
                                item.getProduct().getName()
                        )
                        .distinct()
                        .toList();

        return OrderSummaryDTO.builder()
                .totalSpent(totalSpent)
                .purchasedItems(purchasedItems)
                .build();
    }
}