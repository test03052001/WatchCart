package com.watchcart.dto;

import java.math.BigDecimal;

public class OrderItemResponse {

    private Long watchId;
    private String watchName;
    private Integer quantity;
    private BigDecimal unitPrice;
    private BigDecimal lineTotal;

    public OrderItemResponse(Long watchId, String watchName, Integer quantity,
                             BigDecimal unitPrice, BigDecimal lineTotal) {
        this.watchId = watchId;
        this.watchName = watchName;
        this.quantity = quantity;
        this.unitPrice = unitPrice;
        this.lineTotal = lineTotal;
    }

    public Long getWatchId() {
        return watchId;
    }

    public String getWatchName() {
        return watchName;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public BigDecimal getUnitPrice() {
        return unitPrice;
    }

    public BigDecimal getLineTotal() {
        return lineTotal;
    }
}
