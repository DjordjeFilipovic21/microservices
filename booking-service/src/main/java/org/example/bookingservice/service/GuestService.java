package org.example.bookingservice.service;

import lombok.RequiredArgsConstructor;
import org.example.bookingservice.dto.guest.CreateGuestRequest;
import org.example.bookingservice.dto.guest.GuestResponse;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class GuestService {

    public void createGuest(CreateGuestRequest request) {
        throw new UnsupportedOperationException("Guest creation will be implemented in the next step.");
    }

    public List<GuestResponse> getAllGuests() {
        throw new UnsupportedOperationException("Guest listing will be implemented in the next step.");
    }

    public GuestResponse getGuestById(Long id) {
        throw new UnsupportedOperationException("Guest lookup will be implemented in the next step.");
    }
}
