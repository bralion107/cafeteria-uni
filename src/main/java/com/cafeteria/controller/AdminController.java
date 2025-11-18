package com.cafeteria.controller;

import com.cafeteria.model.Category;
import com.cafeteria.model.Product;
import com.cafeteria.repo.CategoryRepository;
import com.cafeteria.repo.ProductRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin")
public class AdminController {

    private final CategoryRepository categoryRepo;
    private final ProductRepository productRepo;

    public AdminController(CategoryRepository categoryRepo,
                           ProductRepository productRepo) {
        this.categoryRepo = categoryRepo;
        this.productRepo = productRepo;
    }

    // ---------- PANEL PRINCIPAL (/admin) ----------
    @GetMapping
    public String adminHome() {
        return "admin";   // vista con los botones "Categorías" y "Productos"
    }

    // ==========================================================
    // ======================= CATEGORÍAS =======================
    // ==========================================================

    @GetMapping("/categories")
    public String listCategories(Model model) {
        model.addAttribute("categories", categoryRepo.findAll());
        return "admin_categories";
    }

    @GetMapping("/categories/new")
    public String newCategory(Model model) {
        model.addAttribute("category", new Category());
        return "category_form";
    }

    @GetMapping("/categories/edit/{id}")
    public String editCategory(@PathVariable Long id, Model model) {
        Category category = categoryRepo.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Categoría no encontrada: " + id));

        model.addAttribute("category", category);
        return "category_form";
    }

    @PostMapping("/categories/save")
    public String saveCategory(@ModelAttribute Category category) {
        categoryRepo.save(category);
        return "redirect:/admin/categories";
    }

    @GetMapping("/categories/delete/{id}")
    public String deleteCategory(@PathVariable Long id) {
        categoryRepo.deleteById(id);
        return "redirect:/admin/categories";
    }

    // ==========================================================
    // ======================== PRODUCTOS =======================
    // ==========================================================

    @GetMapping("/products")
    public String listProducts(Model model) {
        model.addAttribute("products", productRepo.findAll());
        return "admin_products";
    }

    @GetMapping("/products/new")
    public String newProduct(Model model) {
        model.addAttribute("product", new Product());
        model.addAttribute("categories", categoryRepo.findAll());
        return "product_form";
    }

    @GetMapping("/products/edit/{id}")
    public String editProduct(@PathVariable Long id, Model model) {
        Product product = productRepo.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Producto no encontrado: " + id));

        model.addAttribute("product", product);
        model.addAttribute("categories", categoryRepo.findAll());
        return "product_form";
    }

    @PostMapping("/products/save")
    public String saveProduct(@ModelAttribute Product product,
                              @RequestParam("categoryId") Long categoryId) {

        // Buscar la categoría seleccionada
        Category category = categoryRepo.findById(categoryId)
                .orElseThrow(() -> new IllegalArgumentException("Categoría no encontrada: " + categoryId));

        // Asignarla al producto
        product.setCategory(category);

        // Guardar
        productRepo.save(product);

        return "redirect:/admin/products";
    }

    @GetMapping("/products/delete/{id}")
    public String deleteProduct(@PathVariable Long id) {
        productRepo.deleteById(id);
        return "redirect:/admin/products";
    }
}
