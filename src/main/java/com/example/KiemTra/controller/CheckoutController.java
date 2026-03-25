package com.example.KiemTra.controller;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import jakarta.servlet.http.HttpSession;

import com.example.KiemTra.entity.*;
import com.example.KiemTra.repository.*;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

@Controller
@RequestMapping("/checkout")
public class CheckoutController {

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private OrderDetailRepository orderDetailRepository;

    @Autowired
    private UserRepository userRepository;

    // Hiển thị trang checkout
    @GetMapping
    public String checkoutPage(HttpSession session, Model model) {

        List<CartItem> cart = (List<CartItem>) session.getAttribute("cart");

        if (cart == null || cart.isEmpty()) {
            return "redirect:/cart";
        }

        double total = 0;

        for (CartItem item : cart) {
            total += item.getProduct().getPrice() * item.getQuantity();
        }

        model.addAttribute("cart", cart);
        model.addAttribute("total", total);

        return "checkout";
    }

    // Xác nhận thanh toán
    @PostMapping("/save")
    public String saveOrder(HttpSession session) {

        List<CartItem> cart = (List<CartItem>) session.getAttribute("cart");

        if (cart == null || cart.isEmpty()) {
            return "redirect:/cart";
        }

        double total = 0;

        for (CartItem item : cart) {
            total += item.getProduct().getPrice() * item.getQuantity();
        }

        // Lấy user đang đăng nhập
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String username = auth.getName();

        User user = userRepository.findByUsername(username);

        // Tạo Order
        Order order = new Order();
        order.setTotal(total);
        order.setStatus("Pending");
        order.setCreatedDate(LocalDateTime.now());
        order.setUser(user);

        orderRepository.save(order);

        // Lưu OrderDetail
        for (CartItem item : cart) {

            OrderDetail detail = new OrderDetail();

            detail.setOrderId(order.getId());
            detail.setProductId(item.getProduct().getId());
            detail.setQuantity(item.getQuantity());
            detail.setPrice(item.getProduct().getPrice());

            orderDetailRepository.save(detail);
        }

        // Xóa giỏ hàng
        session.removeAttribute("cart");

        return "success";
    }
}