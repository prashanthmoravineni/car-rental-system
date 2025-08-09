package com.example.CarRentalSystem41.controller;

import com.example.CarRentalSystem41.model.Customer;
import com.example.CarRentalSystem41.service.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/customers")
public class CustomerController {

    @Autowired
    private CustomerService customerService;

    // GET - List all customers
    @GetMapping
    public String getAllCustomers(Model model) {
        model.addAttribute("customers", customerService.getAllCustomers());
        return "customers"; // Template: src/main/resources/templates/customers.html
    }

    // GET - Show form to add a new customer
    @GetMapping("/add")
    public String showAddCustomerForm(Model model) {
        System.out.println(">>> Loading Add Customer Form...");
        model.addAttribute("customer", new Customer());
        return "add-customer"; // Template: src/main/resources/templates/add-customer.html
    }

    // POST - Save new customer
    @PostMapping("/save")
    public String addCustomer(@ModelAttribute Customer customer) {
        System.out.println(">>> Saving Customer: " + customer);
        customerService.saveCustomer(customer);
        return "redirect:/customers";
    }

    // GET - Delete customer by ID
    @GetMapping("/delete/{id}")
    public String deleteCustomer(@PathVariable Long id) {
        System.out.println(">>> Deleting Customer with ID: " + id);
        customerService.deleteCustomer(id);
        return "redirect:/customers";
    }
}
