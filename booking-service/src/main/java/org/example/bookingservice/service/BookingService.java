package org.example.bookingservice.service;

import lombok.RequiredArgsConstructor;
import org.example.bookingservice.dto.booking.BookingResponse;
import org.example.bookingservice.dto.booking.CreateBookingRequest;
import org.example.bookingservice.dto.booking.PricePreviewResponse;
import org.example.bookingservice.dto.booking.UpdateBookingStatusRequest;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class BookingService {

    public void createBooking(CreateBookingRequest request) {
        throw new UnsupportedOperationException("Booking creation will be implemented in the next step.");
    }

    public BookingResponse getBookingById(Long id) {
        throw new UnsupportedOperationException("Booking lookup will be implemented in the next step.");
    }

    public void updateStatus(Long bookingId, UpdateBookingStatusRequest request) {
        throw new UnsupportedOperationException("Booking status update will be implemented in the next step.");
    }

    public PricePreviewResponse getPricePreview(Long bookingId) {
        throw new UnsupportedOperationException("Booking price preview will be implemented in the next step.");
    }
}
