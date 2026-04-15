package org.example.advanturesservice.service;

import org.example.advanturesservice.dto.adventure.ReserveSpotRequest;
import org.example.advanturesservice.exception.BadRequestException;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

@SpringBootTest
@Transactional
class AdventureServiceTest {

    @Autowired
    private AdventureService adventureService;

    @Test
    void reserveSpotShouldIncreaseBookedParticipants() {
        var response = adventureService.reserveSpot(1L, ReserveSpotRequest.builder().participants(2).build());
        assertEquals(6, response.getBookedParticipants());
        assertEquals(6, response.getAvailableSpots());
    }

    @Test
    void reserveSpotShouldFailWhenCapacityExceeded() {
        assertThrows(
                BadRequestException.class,
                () -> adventureService.reserveSpot(1L, ReserveSpotRequest.builder().participants(20).build())
        );
    }

    @Test
    void searchPopularShouldRejectInvalidDateRange() {
        assertThrows(
                BadRequestException.class,
                () -> adventureService.searchPopularAdventures(
                        java.time.LocalDateTime.now().plusDays(1),
                        java.time.LocalDateTime.now(),
                        4.0
                )
        );
    }
}

