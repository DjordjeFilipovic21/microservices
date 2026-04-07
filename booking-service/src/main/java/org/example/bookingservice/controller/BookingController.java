package org.example.bookingservice.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.bookingservice.dto.booking.BookingResponse;
import org.example.bookingservice.dto.booking.CreateBookingRequest;
import org.example.bookingservice.dto.booking.PricePreviewResponse;
import org.example.bookingservice.dto.booking.UpdateBookingStatusRequest;
import org.example.bookingservice.service.BookingService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/bookings")
@RequiredArgsConstructor
public class BookingController {

    private final BookingService bookingService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public void createBooking(@Valid @RequestBody CreateBookingRequest request) {
        bookingService.createBooking(request);
    }

    @GetMapping("/{id}")
    public BookingResponse getBookingById(@PathVariable Long id) {
        return bookingService.getBookingById(id);
    }

    @PutMapping("/{id}/status")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void updateBookingStatus(@PathVariable Long id,
                                    @Valid @RequestBody UpdateBookingStatusRequest request) {
        bookingService.updateStatus(id, request);
    }

    @GetMapping("/{id}/price-preview")
    public PricePreviewResponse getPricePreview(@PathVariable Long id) {
        return bookingService.getPricePreview(id);
    }
}
