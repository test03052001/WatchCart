package com.watchcart.service;

import com.watchcart.dto.OrderItemRequest;
import com.watchcart.dto.OrderRequest;
import com.watchcart.dto.OrderResponse;
import com.watchcart.entity.Order;
import com.watchcart.entity.OrderItem;
import com.watchcart.entity.OrderStatus;
import com.watchcart.entity.Watch;
import com.watchcart.exception.BusinessException;
import com.watchcart.exception.ResourceNotFoundException;
import com.watchcart.mapper.EntityMapper;
import com.watchcart.repository.OrderRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Service
public class OrderService {

    private final OrderRepository orderRepository;
    private final WatchService watchService;

    public OrderService(OrderRepository orderRepository, WatchService watchService) {
        this.orderRepository = orderRepository;
        this.watchService = watchService;
    }

    @Transactional(readOnly = true)
    public List<OrderResponse> findAll() {
        return orderRepository.findAll().stream()
                .map(EntityMapper::toOrderResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public OrderResponse findById(Long id) {
        return EntityMapper.toOrderResponse(getOrder(id));
    }

    @Transactional(readOnly = true)
    public List<OrderResponse> findByCustomerEmail(String email) {
        return orderRepository.findByCustomerEmailOrderByCreatedAtDesc(email).stream()
                .map(EntityMapper::toOrderResponse)
                .toList();
    }

    @Transactional
    public OrderResponse placeOrder(OrderRequest request) {
        Order order = new Order();
        order.setCustomerName(request.getCustomerName());
        order.setCustomerEmail(request.getCustomerEmail());
        order.setAddress(request.getAddress());
        order.setStatus(OrderStatus.PENDING);

        BigDecimal total = BigDecimal.ZERO;
        for (OrderItemRequest itemRequest : request.getItems()) {
            Watch watch = watchService.getWatch(itemRequest.getWatchId());
            if (watch.getStock() < itemRequest.getQuantity()) {
                throw new BusinessException(
                        "Insufficient stock for watch: " + watch.getName() + ". Available: " + watch.getStock());
            }
            OrderItem item = new OrderItem();
            item.setOrder(order);
            item.setWatch(watch);
            item.setQuantity(itemRequest.getQuantity());
            item.setUnitPrice(watch.getPrice());
            order.getItems().add(item);

            watch.setStock(watch.getStock() - itemRequest.getQuantity());
            total = total.add(watch.getPrice().multiply(BigDecimal.valueOf(itemRequest.getQuantity())));
        }

        order.setTotalAmount(total);
        return EntityMapper.toOrderResponse(orderRepository.save(order));
    }

    @Transactional
    public OrderResponse updateStatus(Long id, OrderStatus status) {
        Order order = getOrder(id);
        order.setStatus(status);
        return EntityMapper.toOrderResponse(orderRepository.save(order));
    }

    private Order getOrder(Long id) {
        return orderRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Order not found with id: " + id));
    }
}
