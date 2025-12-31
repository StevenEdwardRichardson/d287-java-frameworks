package com.example.demo.controllers;

import com.example.demo.domain.Part;
import com.example.demo.domain.Product;
import com.example.demo.service.PartService;
import com.example.demo.service.PartServiceImpl;
import com.example.demo.service.ProductService;
import com.example.demo.service.ProductServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.ArrayList;
import java.util.List;

/**
 *
 *
 *
 *
 */
@Controller
public class AddProductController {
    @Autowired
    private ApplicationContext context;
    private PartService partService;
    private List<Part> theParts;
    private static Product product1;
    private Product product;

    @GetMapping("/showFormAddProduct")
    public String showFormAddPart(Model theModel) {
        theModel.addAttribute("parts", partService.findAll());
        product = new Product();
        product1=product;
        theModel.addAttribute("product", product);

        List<Part>availParts=new ArrayList<>();
        for(Part p: partService.findAll()){
            if(!product.getParts().contains(p))availParts.add(p);
        }
        theModel.addAttribute("availparts",availParts);
        theModel.addAttribute("assparts",product.getParts());
        return "productForm";
    }

    @PostMapping("/showFormAddProduct")
    public String submitForm(
            @Valid @ModelAttribute("product") Product product,
            BindingResult bindingResult,
            Model theModel
    ) {
        ProductService productService = context.getBean(ProductServiceImpl.class);

        // Determine if this is an update
        Product existing = null;
        if (product.getId() != 0) {
            existing = productService.findById((int) product.getId());
        }

        // If updating inventory upward, ensure associated parts won't fall below their minimum
        if (existing != null) {
            int oldInv = existing.getInv();
            int newInv = product.getInv();
            int delta = newInv - oldInv;

            if (delta > 0) {
                for (Part p : existing.getParts()) {
                    int projected = p.getInv() - delta;
                    if (projected < p.getMinInv()) {
                        bindingResult.rejectValue(
                                "inv",
                                "error.product",
                                "Cannot increase product inventory by " + delta +
                                        ". Part '" + p.getName() + "' would drop below its minimum (" +
                                        p.getMinInv() + "). Current part inventory: " + p.getInv() + "."
                        );
                    }
                }
            }
        }

        // If errors exist (bean validation or our minInv check), re-render form with lists
        if (bindingResult.hasErrors()) {
            theModel.addAttribute("product", product);

            // Keep associated parts from the existing product (most reliable)
            List<Part> allParts = partService.findAll();
            theModel.addAttribute("parts", allParts);

            if (existing != null) {
                theModel.addAttribute("assparts", existing.getParts());

                List<Part> availParts = new ArrayList<>();
                for (Part p : allParts) {
                    if (!existing.getParts().contains(p)) {
                        availParts.add(p);
                    }
                }
                theModel.addAttribute("availparts", availParts);
            } else {
                // New product case: no associated parts yet
                theModel.addAttribute("assparts", product.getParts());

                List<Part> availParts = new ArrayList<>();
                for (Part p : allParts) {
                    if (!product.getParts().contains(p)) {
                        availParts.add(p);
                    }
                }
                theModel.addAttribute("availparts", availParts);
            }

            return "productForm";
        }

        // No errors: apply inventory adjustment to parts only if product inventory increased
        if (existing != null) {
            int delta = product.getInv() - existing.getInv();
            if (delta > 0) {
                for (Part p : existing.getParts()) {
                    p.setInv(p.getInv() - delta);
                    partService.save(p);
                }
            }

            // Preserve associations by updating the existing entity
            existing.setName(product.getName());
            existing.setPrice(product.getPrice());
            existing.setInv(product.getInv());
            productService.save(existing);

            return "confirmationaddproduct";
        }

        // New product behavior (keep consistent with your existing project rules)
        product.setInv(0);
        productService.save(product);
        return "confirmationaddproduct";
    }

    @GetMapping("/showProductFormForUpdate")
    public String showProductFormForUpdate(@RequestParam("productID") int theId, Model theModel) {
        theModel.addAttribute("parts", partService.findAll());
        ProductService repo = context.getBean(ProductServiceImpl.class);
        Product theProduct = repo.findById(theId);
        product1=theProduct;
    //    this.product=product;
        //set the employ as a model attibute to prepopulate the form
        theModel.addAttribute("product", theProduct);
        theModel.addAttribute("assparts",theProduct.getParts());
        List<Part>availParts=new ArrayList<>();
        for(Part p: partService.findAll()){
            if(!theProduct.getParts().contains(p))availParts.add(p);
        }
        theModel.addAttribute("availparts",availParts);
        //send over to our form
        return "productForm";
    }

    @GetMapping("/deleteproduct")
    public String deleteProduct(@RequestParam("productID") int theId, Model theModel) {
        ProductService productService = context.getBean(ProductServiceImpl.class);
        Product product2=productService.findById(theId);
        for(Part part:product2.getParts()){
            part.getProducts().remove(product2);
            partService.save(part);
        }
        product2.getParts().removeAll(product2.getParts());
        productService.save(product2);
        productService.deleteById(theId);

        return "confirmationdeleteproduct";
    }

    public AddProductController(PartService partService) {
        this.partService = partService;
    }
// make the add and remove buttons work

    @GetMapping("/associatepart")
    public String associatePart(@Valid @RequestParam("partID") int theID, Model theModel){
    //    theModel.addAttribute("product", product);
    //    Product product1=new Product();
        if (product1.getName()==null) {
            return "saveproductscreen";
        }
        else{
        product1.getParts().add(partService.findById(theID));
        partService.findById(theID).getProducts().add(product1);
        ProductService productService = context.getBean(ProductServiceImpl.class);
        productService.save(product1);
        partService.save(partService.findById(theID));
        theModel.addAttribute("product", product1);
        theModel.addAttribute("assparts",product1.getParts());
        List<Part>availParts=new ArrayList<>();
        for(Part p: partService.findAll()){
            if(!product1.getParts().contains(p))availParts.add(p);
        }
        theModel.addAttribute("availparts",availParts);
        return "productForm";}
 //        return "confirmationassocpart";
    }
    @GetMapping("/removepart")
    public String removePart(@RequestParam("partID") int theID, Model theModel){
        theModel.addAttribute("product", product);
      //  Product product1=new Product();
        product1.getParts().remove(partService.findById(theID));
        partService.findById(theID).getProducts().remove(product1);
        ProductService productService = context.getBean(ProductServiceImpl.class);
        productService.save(product1);
        partService.save(partService.findById(theID));
        theModel.addAttribute("product", product1);
        theModel.addAttribute("assparts",product1.getParts());
        List<Part>availParts=new ArrayList<>();
        for(Part p: partService.findAll()){
            if(!product1.getParts().contains(p))availParts.add(p);
        }
        theModel.addAttribute("availparts",availParts);
        return "productForm";
    }
}
