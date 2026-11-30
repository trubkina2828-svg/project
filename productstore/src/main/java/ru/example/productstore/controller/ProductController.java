package ru.example.productstore.controller;

import ru.example.productstore.entity.Product;
import ru.example.productstore.service.ProductService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/products")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping
    public String listProducts(
            @RequestParam(required = false) String keyword,
            @RequestParam(defaultValue = "name") String sortBy,
            Model model) {

        if (keyword != null && !keyword.isBlank()) {
            model.addAttribute("products",
                    productService.searchProducts(keyword));
        } else {
            if (!sortBy.equals("name")
                    && !sortBy.equals("price")
                    && !sortBy.equals("quantity")) {
                sortBy = "name";
            }

            model.addAttribute("products",
                    productService.getAllProductsSorted(sortBy));
        }

        model.addAttribute("keyword", keyword);
        model.addAttribute("sortBy", sortBy);

        return "products";
    }

    @GetMapping("/new")
    public String showAddForm(Model model) {
        model.addAttribute("product", new Product());
        return "product-form";
    }

    @PostMapping("/save")
    public String saveProduct(
            @Valid @ModelAttribute("product") Product product,
            BindingResult result) {

        if (result.hasErrors()) {
            return "product-form";
        }

        productService.saveProduct(product);
        return "redirect:/products";
    }

    @GetMapping("/edit/{id}")
    public String editProduct(@PathVariable Long id, Model model) {
        model.addAttribute("product",
                productService.getProductById(id));
        return "product-form";
    }

    @PostMapping("/delete/{id}")
    public String deleteProduct(@PathVariable Long id) {
        productService.deleteProduct(id);
        return "redirect:/products";
    }
}
