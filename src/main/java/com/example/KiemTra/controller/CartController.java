package com.example.KiemTra.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import jakarta.servlet.http.HttpSession;

import com.example.KiemTra.entity.CartItem;
import com.example.KiemTra.entity.Product;
import com.example.KiemTra.repository.ProductRepository;

@Controller
@RequestMapping("/cart")
public class CartController {

    @Autowired
    ProductRepository productRepo;

    // Lấy giỏ hàng từ session
    private List<CartItem> getCart(HttpSession session) {

        List<CartItem> cart = (List<CartItem>) session.getAttribute("cart");

        if (cart == null) {
            cart = new ArrayList<>();
            session.setAttribute("cart", cart);
        }

        return cart;
    }

    // Thêm sản phẩm vào giỏ
    @GetMapping("/add/{id}")
    public String add(@PathVariable int id, HttpSession session) {

        List<CartItem> cart = getCart(session);

        for (CartItem item : cart) {

            if (item.getProduct().getId() == id) {
                item.setQuantity(item.getQuantity() + 1);
                return "redirect:/products";
            }

        }

        Product p = productRepo.findById(id).get();

        CartItem item = new CartItem();
        item.setProduct(p);
        item.setQuantity(1);

        cart.add(item);

        return "redirect:/products";
    }

    // Hiển thị giỏ hàng
    @GetMapping("")
    public String cart(HttpSession session, Model model) {

        List<CartItem> cart = getCart(session);

        double total = 0;

        for (CartItem item : cart) {

            if (item.getProduct() != null) {
                total += item.getTotal();
            }

        }

        model.addAttribute("cart", cart);
        model.addAttribute("cartTotal", total);

        return "cart";
    }

    // Xóa sản phẩm khỏi giỏ
    @GetMapping("/remove/{id}")
    public String remove(@PathVariable int id, HttpSession session) {

        List<CartItem> cart = getCart(session);

        cart.removeIf(item -> item.getProduct().getId() == id);

        return "redirect:/cart";
    }

    // Cập nhật số lượng
    @PostMapping("/update")
    public String update(@RequestParam int id,
            @RequestParam int quantity,
            HttpSession session) {

        List<CartItem> cart = getCart(session);

        for (CartItem item : cart) {

            if (item.getProduct().getId() == id) {

                item.setQuantity(quantity);

            }

        }

        return "redirect:/cart";
    }

}