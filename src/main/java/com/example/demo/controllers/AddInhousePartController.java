package com.example.demo.controllers;

import com.example.demo.domain.InhousePart;
import com.example.demo.service.PartService;
import com.example.demo.service.PartServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import javax.validation.Valid;

@Controller
public class AddInhousePartController {

    @Autowired
    private ApplicationContext context;

    @GetMapping("/showFormAddInPart")
    public String showFormAddInPart(Model model) {
        model.addAttribute("inhousepart", new InhousePart());
        return "InhousePartForm";
    }

    @PostMapping("/showFormAddInPart")
    public String submitInhousePart(
            @Valid @ModelAttribute("inhousepart") InhousePart inhousePart,
            BindingResult bindingResult,
            Model model
    ) {
        validateMinMaxInventory(inhousePart, bindingResult);

        if (bindingResult.hasErrors()) {
            model.addAttribute("inhousepart", inhousePart);
            return "InhousePartForm";
        }

        PartService repo = context.getBean(PartServiceImpl.class);
        repo.save(inhousePart);

        return "confirmationaddpart";
    }

    private void validateMinMaxInventory(InhousePart part, BindingResult bindingResult) {
        int min = part.getMinInv();
        int max = part.getMaxInv();
        int inv = part.getInv();

        // Guardrail: min must be <= max
        if (min > max) {
            bindingResult.rejectValue("minInv", "error.part",
                    "Minimum inventory cannot be greater than maximum inventory.");
            bindingResult.rejectValue("maxInv", "error.part",
                    "Maximum inventory cannot be less than minimum inventory.");
            return; // range is invalid; no point checking inv vs min/max
        }

        // H: Low inventory error
        if (inv < min) {
            bindingResult.rejectValue("inv", "error.part",
                    "Inventory is below the minimum allowed (" + min + ").");
        }

        // H: High inventory error
        if (inv > max) {
            bindingResult.rejectValue("inv", "error.part",
                    "Inventory is above the maximum allowed (" + max + ").");
        }
    }
}
