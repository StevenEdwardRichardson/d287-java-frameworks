package com.example.demo.controllers;

import com.example.demo.domain.Part;
import com.example.demo.domain.Product;
import com.example.demo.service.PartService;
import com.example.demo.service.ProductService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
public class MainScreenController {

    private final PartService partService;
    private final ProductService productService;

    public MainScreenController(PartService partService, ProductService productService) {
        this.partService = partService;
        this.productService = productService;
    }

    // Optional but helpful: makes "/" always go to your main screen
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
}
