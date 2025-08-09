package com.example.CarRentalSystem41.controller;



import com.example.CarRentalSystem41.model.Booking;
import com.example.CarRentalSystem41.model.Car;
import com.example.CarRentalSystem41.model.Customer;
import com.example.CarRentalSystem41.service.BookingService;
import com.example.CarRentalSystem41.service.CarService;
import com.example.CarRentalSystem41.service.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/bookings")
public class BookingController {

    @Autowired
    private BookingService bookingService;

    @Autowired
    private CarService carService;

    @Autowired
    private CustomerService customerService;

    @GetMapping
    public String getAllBookings(Model model) {
        model.addAttribute("bookings", bookingService.getAllBookings());
        return "bookings";
    }

    @GetMapping("/add")
    public String showAddBookingForm(Model model) {
        model.addAttribute("booking", new Booking());
        model.addAttribute("cars", carService.getAllCars());
        model.addAttribute("customers", customerService.getAllCustomers());
        return "add-booking";
    }

    @PostMapping("/add")
    public String addBooking(@ModelAttribute Booking booking) {
        bookingService.saveBooking(booking);
        return "redirect:/bookings";
    }

    @GetMapping("/delete/{id}")
    public String deleteBooking(@PathVariable Long id) {
        bookingService.deleteBooking(id);
        return "redirect:/bookings";
    }
}