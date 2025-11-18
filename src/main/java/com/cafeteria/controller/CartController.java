package com.cafeteria.controller;

import com.cafeteria.service.CartService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/cart")
public class CartController {

    private final CartService cart;

    public CartController(CartService cart) {
        this.cart = cart;
    }

    // Ver carrito  ->  GET /cart
    @GetMapping
    public String view(Model model) {
        model.addAttribute("items", cart.getItems());   // lista de CartItem
        model.addAttribute("total", cart.getTotal());   // total BigDecimal

        // por compatibilidad, también los nombres antiguos:
        model.addAttribute("cartItems", cart.getItems());
        model.addAttribute("cartTotal", cart.getTotal());

        return "cart";
    }

    // Agregar producto  -> soporta GET y POST /cart/add/{id}
    @RequestMapping(value = "/add/{id}", method = {RequestMethod.GET, RequestMethod.POST})
    public String add(@PathVariable("id") Long id) {
        cart.add(id);
        return "redirect:/";
    }

    // Quitar un producto del carrito  -> GET/POST /cart/remove/{id}
    @RequestMapping(value = "/remove/{id}", method = {RequestMethod.GET, RequestMethod.POST})
    public String remove(@PathVariable("id") Long id) {
        cart.remove(id);
        return "redirect:/cart";
    }

    // Vaciar carrito  -> GET/POST /cart/clear
    @RequestMapping(value = "/clear", method = {RequestMethod.GET, RequestMethod.POST})
    public String clear() {
        cart.clear();
        return "redirect:/cart";
    }
}
