package cz.ivosahlik.stickers_store.service;

import cz.ivosahlik.stickers_store.dto.OrderRequestDto;
import cz.ivosahlik.stickers_store.dto.OrderResponseDto;

import java.util.List;

public interface IOrderService {

    void createOrder(OrderRequestDto orderRequest);

    List<OrderResponseDto> getCustomerOrders();

    List<OrderResponseDto> getAllPendingOrders();

    void updateOrderStatus(Long orderId, String orderStatus);
}
