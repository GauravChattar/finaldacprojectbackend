package com.fleetmanagement.backend.controller;

import com.fleetmanagement.backend.dto.BookingDTO;
import com.fleetmanagement.backend.service.DriverService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/drivers")
public class DriverController {

    private final DriverService driverService;

    public DriverController(DriverService driverService) {
        this.driverService = driverService;
    }

    // Dashboard: Returns assigned trips for the logged-in driver
    @GetMapping("/{userId}/dashboard")
    public ResponseEntity<List<BookingDTO>> getDashboard(@PathVariable Long userId) {
        return ResponseEntity.ok(driverService.getAssignedBookings(userId));
    }

    @PostMapping("/bookings/{bookingId}/accept")
    public ResponseEntity<String> acceptTrip(@PathVariable Long bookingId) {
        driverService.acceptBooking(bookingId);
        return ResponseEntity.ok("Trip accepted successfully.");
    }

    @PostMapping("/bookings/{bookingId}/cancel")
    public ResponseEntity<String> cancelTrip(@PathVariable Long bookingId) {
        driverService.driverCancelBooking(bookingId);
        return ResponseEntity.ok("Trip cancelled and reassigned silently.");
    }
}