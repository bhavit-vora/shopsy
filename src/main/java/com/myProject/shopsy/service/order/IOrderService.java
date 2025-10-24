package com.myProject.shopsy.service.order;

import com.myProject.shopsy.dto.OrderDto;
import com.myProject.shopsy.model.Order;

import java.util.List;

public interface IOrderService {
    Order placeOrder(Long userId);
    OrderDto getOrder(Long orderId);

    List<OrderDto> getUserOrders(Long userId);

    OrderDto convertToDto(Order order);
}
