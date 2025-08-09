package com.example.CarRentalSystem41.controller;

import com.example.CarRentalSystem41.model.Car;
import com.example.CarRentalSystem41.service.CarService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/cars")
public class CarController {

    @Autowired
    private CarService carService;

    // GET - List all cars
    @GetMapping
    public String getAllCars(Model model) {
        model.addAttribute("cars", carService.getAllCars());
        return "cars"; // Template name should match src/main/resources/templates/cars.html
    }

    // GET - Show form to add a new car
    @GetMapping("/add")
    public String showAddCarForm(Model model) {
        System.out.println(">>> Loading Add Car Form...");
        model.addAttribute("car", new Car());
        return "add-car"; // Template name should match src/main/resources/templates/add-car.html
    }

    // POST - Save new car (changed from /add to /save to avoid mapping conflict)
    @PostMapping("/save")
    public String addCar(@ModelAttribute Car car) {
        System.out.println(">>> Saving Car: " + car);
        carService.saveCar(car);
        return "redirect:/cars"; // Redirect to the list page after saving
    }

    // GET - Delete car by ID
    @GetMapping("/delete/{id}")
    public String deleteCar(@PathVariable Long id) {
        System.out.println(">>> Deleting Car with ID: " + id);
        carService.deleteCar(id);
        return "redirect:/cars";
    }
}
