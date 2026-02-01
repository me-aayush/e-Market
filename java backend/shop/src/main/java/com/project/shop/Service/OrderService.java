package com.project.shop.Service;

import com.project.shop.Repository.OrderRepo;
import com.project.shop.Repository.ProductRepo;
import com.project.shop.model.Order;
import com.project.shop.model.OrderItem;
import com.project.shop.model.Product;
import com.project.shop.model.dto.OrderItemRequest;
import com.project.shop.model.dto.OrderItemResponse;
import com.project.shop.model.dto.OrderRequest;
import com.project.shop.model.dto.OrderResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.UUID;

@Service
public class OrderService {

    @Autowired
    private ProductRepo productRepo;
    @Autowired
    private OrderRepo orderRepo;

    public OrderResponse placeOrder(OrderRequest request) {

        Order order = new Order();
        String orderId = "ORD" + UUID.randomUUID().toString().substring(0,8).toUpperCase();
        order.setOrderId(orderId);
        order.setCustomerName(request.customerName());
        order.setEmail(request.email());
        order.setStatus("PLACED");
        order.setOrderDate(LocalDate.now());

        List<OrderItem> orderItems = new ArrayList<>();
        for (OrderItemRequest itemReq : request.items()) {

            Product product = productRepo.findById(itemReq.productId())
                    .orElseThrow(() -> new RuntimeException("Product not found"));

            product.setStockQuantity(product.getStockQuantity() - itemReq.quantity());
            productRepo.save(product);

            OrderItem orderItem = OrderItem.builder()
                    .product(product)
                    .quantity(itemReq.quantity())
                    .totalPrice(product.getPrice().multiply(BigDecimal.valueOf(itemReq.quantity())))
                    .order(order)
                    .build();
            orderItems.add(orderItem);

        }

        order.setOrderItems(orderItems);
        Order savedOrder = orderRepo.save(order);

        List<OrderItemResponse> itemResponses = new ArrayList<>();
        for (OrderItem item : order.getOrderItems()) {
            OrderItemResponse orderItemResponse = new OrderItemResponse(
                    item.getProduct().getName(),
                    item.getQuantity(),
                    item.getTotalPrice()
            );
            itemResponses.add(orderItemResponse);
        }

        OrderResponse orderResponse = new OrderResponse(
                savedOrder.getOrderId(),
                savedOrder.getCustomerName(),
                savedOrder.getEmail(),
                savedOrder.getStatus(),
                savedOrder.getOrderDate(),
                itemResponses
        );

        return orderResponse;
    }

    public List<OrderResponse> getAllOrderResponses() {

        List<Order> orders= orderRepo.findAll();
        List<OrderResponse> or=new ArrayList<>();

        for(Order obj:orders)
        {
            List<OrderItemResponse> listy=new ArrayList<>();

            for(OrderItem obb:obj.getOrderItems())
            {
                OrderItemResponse orderItemResponse=new OrderItemResponse(obb.getProduct().getName(),obb.getQuantity(),obb.getTotalPrice());
                listy.add(orderItemResponse);
            }
           OrderResponse ob=new OrderResponse(obj.getOrderId(),
                   obj.getCustomerName(),obj.getEmail(),obj.getStatus()
                   ,obj.getOrderDate(),listy);
           or.add(ob);

        }

        return or;

    }
}