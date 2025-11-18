package com.cafeteria.controller;

import com.cafeteria.model.Order;
import com.cafeteria.model.OrderItem;
import com.cafeteria.model.Product;
import com.cafeteria.repo.OrderRepository;
import com.cafeteria.repo.ProductRepository;
import com.cafeteria.service.CartService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.math.BigDecimal;

@Controller
@RequestMapping("/order")
public class OrderController {

    private final CartService cart;
    private final OrderRepository orderRepo;
    private final ProductRepository productRepo;

    public OrderController(CartService cart,
                           OrderRepository orderRepo,
                           ProductRepository productRepo) {
        this.cart = cart;
        this.orderRepo = orderRepo;
        this.productRepo = productRepo;
    }

    @GetMapping("/checkout")
    public String checkout(Model model) {
        // si el carrito está vacío, mándalo al carrito
        if (cart.isEmpty()) {
            return "redirect:/cart";
        }
        model.addAttribute("order", new Order());
        model.addAttribute("total", cart.getTotal());
        return "checkout";
    }

    @PostMapping("/place")
    public String place(@Valid @ModelAttribute("order") Order order,
                        BindingResult br,
                        Model model) {

        if (cart.isEmpty()) {
            br.reject("cart.empty", "Tu carrito está vacío.");
        }

        if (br.hasErrors()) {
            model.addAttribute("total", cart.getTotal());
            return "checkout";
        }

        // Construir los OrderItem desde el carrito
        cart.getItems().forEach(ci -> {
            OrderItem oi = new OrderItem();
            oi.setOrder(order);

            // buscamos el producto real por id y lo asignamos
            Product prod = productRepo.getReferenceById(ci.getProductId());
            oi.setProduct(prod);

            oi.setQuantity(ci.getQuantity());
            oi.setUnitPrice(ci.getPrice());

            order.getItems().add(oi);
        });

        // guardar pedido
        orderRepo.save(order);
        BigDecimal total = cart.getTotal();
        cart.clear();

        model.addAttribute("orderId", order.getId());
        model.addAttribute("total", total);
        return "order_success";
    }
}
