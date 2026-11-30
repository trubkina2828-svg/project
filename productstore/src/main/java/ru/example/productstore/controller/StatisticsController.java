package ru.example.productstore.controller;

import ru.example.productstore.service.ProductService;
import ru.example.productstore.user.UserRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class StatisticsController {

    private final ProductService productService;
    private final UserRepository userRepository;

    public StatisticsController(
            ProductService productService,
            UserRepository userRepository) {
        this.productService = productService;
        this.userRepository = userRepository;
    }

    @GetMapping("/statistics")
    public String showStatistics(Model model) {

        var products = productService.getAllProducts();

        long userCount = userRepository.count();
        long productCount = products.size();

        int totalQuantity = products.stream()
                .mapToInt(product -> product.getQuantity())
                .sum();

        long adminCount = userRepository.countByRole("ADMIN");
        long sellerCount = userRepository.countByRole("SELLER");
        long warehouseCount = userRepository.countByRole("WAREHOUSE");

        model.addAttribute("userCount", userCount);
        model.addAttribute("productCount", productCount);
        model.addAttribute("totalQuantity", totalQuantity);

        model.addAttribute("adminCount", adminCount);
        model.addAttribute("sellerCount", sellerCount);
        model.addAttribute("warehouseCount", warehouseCount);

        return "statistics";
    }
}
