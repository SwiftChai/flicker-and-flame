package com.example.demo.controllers;
import com.example.demo.domain.OutsourcedPart;
import com.example.demo.domain.Product;
import com.example.demo.domain.Part;
import com.example.demo.repositories.OutsourcedPartRepository;
import com.example.demo.repositories.PartRepository;
import com.example.demo.repositories.ProductRepository;
import com.example.demo.service.OutsourcedPartService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.Optional;

@Controller
public class BuyController {

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private PartRepository partRepository;

    @PostMapping("/buyProduct")
    public String buyProduct(@RequestParam("productID") int productID, RedirectAttributes redirectAttributes) {
        Optional<Product> productOptional = productRepository.findById(Long.valueOf(productID));

        if (productOptional.isPresent()) {
            Product product = productOptional.get();

            if (product.getInv() > 0) {
                product.setInv(product.getInv() - 1);
                productRepository.save(product);
                redirectAttributes.addFlashAttribute("success", "Item has been purchased!");
                return "redirect:/purchaseSuccess";
            } else {
                redirectAttributes.addFlashAttribute("error", "Product is sold out!");
                return "redirect:/purchaseError";
            }
        }
        redirectAttributes.addFlashAttribute("error", "Product doesn't exist!");
        return "redirect:/purchaseError";
    }
    @PostMapping("/buyPart")
    public String buyPart(@RequestParam("partID") Long partID, RedirectAttributes redirectAttributes) {
        Optional<Part> partOptional = partRepository.findById(partID);

        if (partOptional.isPresent()) {
            Part part = partOptional.get();
            if (part.getInv() > 0) {
                part.setInv(part.getInv() - 1);
                partRepository.save(part);
                redirectAttributes.addFlashAttribute("success", "Part has been purchased!");
                return "redirect:/purchaseSuccess";
            } else {
                redirectAttributes.addFlashAttribute("error", "Part is sold out!");
                return "redirect:/purchaseError";
               }
            }

        redirectAttributes.addFlashAttribute("error", "Part doesn't exist!");
        return "redirect:/purchaseError";
        }

    }



