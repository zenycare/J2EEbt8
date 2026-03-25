package com.example.KiemTra.controller;

import com.example.KiemTra.entity.Product;
import com.example.KiemTra.repository.ProductRepository;
import com.example.KiemTra.repository.CategoryRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;

@Controller
public class ProductController {

    @Autowired
    ProductRepository productRepo;

    @Autowired
    CategoryRepository categoryRepo;

    @GetMapping({ "/", "/products" })
    public String products(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) Integer category,
            @RequestParam(defaultValue = "asc") String sort,
            Model model) {

        Sort s = Sort.by("price");

        if (sort.equals("desc")) {
            s = s.descending();
        }

        Page<Product> productPage;

        // lọc theo category
        if (category != null) {

            productPage = productRepo.findByCategoryId(
                    category,
                    PageRequest.of(page, 5, s));

        }

        // search theo tên
        else if (keyword != null && !keyword.isEmpty()) {

            productPage = productRepo.findByNameContaining(
                    keyword,
                    PageRequest.of(page, 5, s));

        }

        // hiển thị tất cả
        else {

            productPage = productRepo.findAll(
                    PageRequest.of(page, 5, s));

        }

        model.addAttribute("products", productPage.getContent());
        model.addAttribute("totalPages", productPage.getTotalPages());
        model.addAttribute("currentPage", page);

        model.addAttribute("categories", categoryRepo.findAll());

        model.addAttribute("keyword", keyword);
        model.addAttribute("sort", sort);
        model.addAttribute("category", category);

        return "products";
    }
}