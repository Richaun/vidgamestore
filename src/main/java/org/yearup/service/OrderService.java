package org.yearup.service;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import org.yearup.models.*;
import org.yearup.repository.OrderLineItemRepository;
import org.yearup.repository.OrderRepository;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Service
public class OrderService
{
    private final OrderRepository orderRepository;
    private final OrderLineItemRepository lineItemRepository;
    private final ShoppingCartService shoppingCartService;
    private final ProfileService profileService;

    public OrderService(OrderRepository orderRepository,
                        OrderLineItemRepository lineItemRepository,
                        ShoppingCartService shoppingCartService,
                        ProfileService profileService)
    {
        this.orderRepository = orderRepository;
        this.lineItemRepository = lineItemRepository;
        this.shoppingCartService = shoppingCartService;
        this.profileService = profileService;
    }

    @Transactional
    public Order checkout(int userId)
    {
        ShoppingCart cart = shoppingCartService.getByUserId(userId);
        Profile profile = profileService.getByUserId(userId);

        if (cart.getItems().isEmpty() || profile == null)
        {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST);
        }

        Order order = new Order();
        order.setUserId(userId);
        order.setDate(LocalDateTime.now());
        order.setAddress(profile.getAddress());
        order.setCity(profile.getCity());
        order.setState(profile.getState());
        order.setZip(profile.getZip());
        order = orderRepository.save(order);

        for (ShoppingCartItem item : cart.getItems().values())
        {
            BigDecimal price = item.getProduct().getPrice();
            BigDecimal fullPrice = price.multiply(BigDecimal.valueOf(item.getQuantity()));

            OrderLineItem line = new OrderLineItem();
            line.setOrderId(order.getOrderId());
            line.setProductId(item.getProductId());
            line.setSalesPrice(price);
            line.setQuantity(item.getQuantity());
            line.setDiscount(fullPrice.subtract(item.getLineTotal()));
            lineItemRepository.save(line);
        }

        shoppingCartService.clearCart(userId);
        return order;
    }
}