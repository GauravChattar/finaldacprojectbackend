package com.fleetmanagement.backend.controller;

import com.fleetmanagement.backend.dto.BookingDTO;
import com.fleetmanagement.backend.dto.TripEndRequestDTO; // You'll need this DTO
import com.fleetmanagement.backend.dto.TripStartRequestDTO;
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

    // 1. Dashboard: Returns assigned trips
    @GetMapping("/{userId}/dashboard")
    public ResponseEntity<List<BookingDTO>> getDashboard(@PathVariable Long userId) {
        return ResponseEntity.ok(driverService.getAssignedBookings(userId));
    }

    // 2. Accept Trip
    @PostMapping("/bookings/{bookingId}/accept")
    public ResponseEntity<String> acceptTrip(@PathVariable Long bookingId) {
        driverService.acceptBooking(bookingId);
        return ResponseEntity.ok("Trip accepted successfully.");
    }

    // 3. Start Trip (When driver picks up the user)
    @PostMapping("/bookings/{bookingId}/start")
    public ResponseEntity<String> startTrip(@RequestBody TripStartRequestDTO request) {
        driverService.startTrip(request);
        return ResponseEntity.ok("Trip started. Drive safe!");
    }

    // 4. Complete Trip (The big one!)
    // This triggers the Pricing, Settlement, Bank Update, and 6hr Cooling Period
    @PostMapping("/bookings/complete")
    public ResponseEntity<String> completeTrip(@RequestBody TripEndRequestDTO request) {
        driverService.completeTrip(request);
        return ResponseEntity.ok("Trip completed. You are now in a 6-hour cooling period.");
    }

    // 5. Cancel/Reassign Trip
    @PostMapping("/bookings/{bookingId}/cancel")
    public ResponseEntity<String> cancelTrip(@PathVariable Long bookingId) {
        driverService.driverCancelBooking(bookingId);
        return ResponseEntity.ok("Trip cancelled and reassigned silently.");
    }
}