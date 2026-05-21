package com.watchcart.mapper;

import com.watchcart.dto.CategoryResponse;
import com.watchcart.dto.OrderItemResponse;
import com.watchcart.dto.OrderResponse;
import com.watchcart.dto.WatchResponse;
import com.watchcart.entity.Category;
import com.watchcart.entity.Order;
import com.watchcart.entity.OrderItem;
import com.watchcart.entity.Watch;

import java.math.BigDecimal;
import java.util.List;

public final class EntityMapper {

    private EntityMapper() {
    }

    public static CategoryResponse toCategoryResponse(Category category) {
        return new CategoryResponse(category.getId(), category.getName(), category.getDescription());
    }

    public static WatchResponse toWatchResponse(Watch watch) {
        Long categoryId = null;
        String categoryName = null;
        if (watch.getCategory() != null) {
            categoryId = watch.getCategory().getId();
            categoryName = watch.getCategory().getName();
        }
        return new WatchResponse(
                watch.getId(),
                watch.getName(),
                watch.getBrand(),
                watch.getPrice(),
                watch.getDescription(),
                watch.getImageUrl(),
                watch.getStock(),
                watch.getFeatured(),
                categoryId,
                categoryName
        );
    }

    public static OrderResponse toOrderResponse(Order order) {
        List<OrderItemResponse> items = order.getItems().stream()
                .map(EntityMapper::toOrderItemResponse)
                .toList();
        return new OrderResponse(
                order.getId(),
                order.getCustomerName(),
                order.getCustomerEmail(),
                order.getAddress(),
                order.getTotalAmount(),
                order.getStatus(),
                order.getCreatedAt(),
                items
        );
    }

    private static OrderItemResponse toOrderItemResponse(OrderItem item) {
        BigDecimal lineTotal = item.getUnitPrice().multiply(BigDecimal.valueOf(item.getQuantity()));
        return new OrderItemResponse(
                item.getWatch().getId(),
                item.getWatch().getName(),
                item.getQuantity(),
                item.getUnitPrice(),
                lineTotal
        );
    }
}
