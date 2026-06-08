package com.attraction.session20_bai03.controller;

import com.attraction.session20_bai03.dto.OrderSummaryDTO;
import com.attraction.session20_bai03.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/inventory/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    @GetMapping("/my-summary")
    public OrderSummaryDTO getSummary() {

        return orderService.getMySummary();
    }
}