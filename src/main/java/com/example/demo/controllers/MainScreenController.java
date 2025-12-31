package com.example.demo.controllers;

import com.example.demo.domain.Part;
import com.example.demo.domain.Product;
import com.example.demo.repositories.ProductRepository;
import com.example.demo.service.PartService;
import com.example.demo.service.ProductService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;
import java.util.Optional;

@Controller
public class MainScreenController {

    private final PartService partService;
    private final ProductService productService;
    private final ProductRepository productRepository;

    public MainScreenController(PartService partService,
                                ProductService productService,
                                ProductRepository productRepository) {
        this.partService = partService;
        this.productService = productService;
        this.productRepository = productRepository;
    }

    @GetMapping("/")
    public String homeRedirect() {
        return "redirect:/mainscreen";
    }

    @GetMapping("/mainscreen")
    public String listPartsAndProducts(
            Model model,
            @RequestParam(value = "partkeyword", required = false) String partkeyword,
            @RequestParam(value = "productkeyword", required = false) String productkeyword
    ) {
        List<Part> partList = partService.listAll(partkeyword);
        model.addAttribute("parts", partList);
        model.addAttribute("partkeyword", partkeyword);

        List<Product> productList = productService.listAll(productkeyword);
        model.addAttribute("products", productList);
        model.addAttribute("productkeyword", productkeyword);

        return "mainscreen";
    }

    @GetMapping("/about")
    public String about() {
        return "about";
    }

    // F: Buy Now button endpoint
    @GetMapping("/buyProduct")
    public String buyProduct(@RequestParam("productID") Long productID,
                             RedirectAttributes redirectAttributes) {

        Optional<Product> opt = productRepository.findById(productID);

        if (opt.isEmpty()) {
            redirectAttributes.addFlashAttribute("message", "Purchase failed: product not found.");
            return "redirect:/mainscreen";
        }

        Product product = opt.get();

        if (product.getInv() > 0) {
            product.setInv(product.getInv() - 1);
            productRepository.save(product);
            redirectAttributes.addFlashAttribute("message",
                    "Purchase successful: " + product.getName() + " purchased.");
        } else {
            redirectAttributes.addFlashAttribute("message",
                    "Purchase failed: " + product.getName() + " is out of stock.");
        }

        return "redirect:/mainscreen";
    }
}
