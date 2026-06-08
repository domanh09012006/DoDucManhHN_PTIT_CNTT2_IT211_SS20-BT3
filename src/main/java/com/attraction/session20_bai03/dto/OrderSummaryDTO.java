package com.attraction.session20_bai03.dto;

import lombok.*;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OrderSummaryDTO {

    private double totalSpent;

    private List<String> purchasedItems;
}