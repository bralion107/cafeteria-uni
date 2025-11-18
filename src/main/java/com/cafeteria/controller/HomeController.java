package com.cafeteria.controller;

import com.cafeteria.repo.CategoryRepository;
import com.cafeteria.repo.ProductRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class HomeController {

    private final ProductRepository productRepo;
    private final CategoryRepository categoryRepo;

    public HomeController(ProductRepository productRepo, CategoryRepository categoryRepo) {
        this.productRepo = productRepo;
        this.categoryRepo = categoryRepo;
    }

    @GetMapping("/")
    public String home(@RequestParam(value = "cat", required = false) Long catId,
                       Model model) {
        model.addAttribute("categories", categoryRepo.findAll());
        if (catId == null) {
            model.addAttribute("products", productRepo.findAll());
        } else {
            model.addAttribute("products", productRepo.findByCategoryId(catId));
        }
        return "index";
    }
}
