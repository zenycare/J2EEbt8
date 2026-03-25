package com.example.KiemTra.controller;

import com.example.KiemTra.entity.CartItem;
import com.example.KiemTra.entity.Order;
import com.example.KiemTra.entity.OrderDetail;
import com.example.KiemTra.repository.OrderDetailRepository;
import com.example.KiemTra.repository.OrderRepository;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import java.util.List;

@Controller
public class OrderController {

    @Autowired
    OrderRepository orderRepo;

    @Autowired
    OrderDetailRepository detailRepo;

    @PostMapping("/checkout")
    public String checkout(HttpSession session) {

        List<CartItem> cart = (List<CartItem>) session.getAttribute("cart");

        if (cart == null || cart.isEmpty())
            return "redirect:/cart";

        Order order = new Order();

        double total = 0;

        for (CartItem item : cart)
            total += item.getTotal();

        order.setTotal(total);

        orderRepo.save(order);

        for (CartItem item : cart) {

            OrderDetail d = new OrderDetail();

            d.setOrderId(order.getId());
            d.setProductId(item.getProduct().getId());
            d.setQuantity(item.getQuantity());
            d.setPrice(item.getProduct().getPrice());

            detailRepo.save(d);
        }

        session.removeAttribute("cart");

        return "redirect:/products";
    }
}