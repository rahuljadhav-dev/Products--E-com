package com.example.products.E_Com.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.example.products.E_Com.entities.Product;
import com.example.products.E_Com.implservice.ImplProductService;

@RequestMapping("/products")
@Controller
public class ProductControllerMVC {

    @Autowired
    private ImplProductService service;

    @PostMapping("/save")
    public String saveProduct(@ModelAttribute Product product) {
        service.saveProduct(product);
        return "redirect:/products/showAll";
    }

    @GetMapping("/showAll")
    public String getProducts(Model model) {
        model.addAttribute("products", service.getAllProducts());
        return "products"; // products.html
    }

    @GetMapping("/show/{id}")
    public String showProductById(@PathVariable("id") Long id, Model model) {
        model.addAttribute("product", service.getProductById(id));
        return "product-details"; // product-details.html
    }

    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("product", new Product());
        return "add-product"; // add-product.html
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable("id") Long id, Model model) {
        model.addAttribute("product", service.getProductById(id));
        return "edit-product"; // edit-product.html
    }

    @PostMapping("/update/{id}")
    public String updateProduct(@PathVariable("id") Long id, @ModelAttribute Product product) {
        service.updateProducts(id, product);
        return "redirect:/products/showAll";
    }

    @GetMapping("/delete/{id}")
    public String deleteProduct(@PathVariable("id") Long id) {
        service.deleteProduct(id);
        return "redirect:/products/showAll";
    }
}
