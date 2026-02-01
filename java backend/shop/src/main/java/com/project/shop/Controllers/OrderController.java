package com.project.shop.Controllers;

import com.project.shop.Service.OrderService;
import com.project.shop.model.dto.OrderRequest;
import com.project.shop.model.dto.OrderResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.AutoConfigureOrder;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin
public class OrderController {


    @Autowired
    private OrderService odservice;

   @PostMapping("/orders/place")
    public ResponseEntity<OrderResponse>   placeOrder(@RequestBody OrderRequest orderRequest)
    {
          OrderResponse orderResponse=odservice.placeOrder(orderRequest);

          return new ResponseEntity<>(orderResponse, HttpStatus.OK);
    }
    @GetMapping("/orders")
    public ResponseEntity<List<OrderResponse>>   getAll()
    {
        List<OrderResponse> list=odservice.getAllOrderResponses();

        return new ResponseEntity<>(list, HttpStatus.OK);
    }
}
