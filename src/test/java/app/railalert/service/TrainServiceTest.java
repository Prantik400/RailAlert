package app.railalert.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verifyNoInteractions;

import java.time.LocalDate;
import java.time.ZoneId;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import app.railalert.exception.InvalidTrainSearchException;
import app.railalert.provider.RailwayDataProvider;

class TrainServiceTest {

    private RailwayDataProvider provider;
    private TrainService trainService;

    @BeforeEach
    void setUp() {
        provider = mock(RailwayDataProvider.class);
        trainService = new TrainService(provider);
    }

    @Test
    void shouldRejectSameSourceAndDestination() {

        LocalDate journeyDate =
                LocalDate.now(ZoneId.of("Asia/Kolkata")).plusDays(1);

        InvalidTrainSearchException exception = assertThrows(
                InvalidTrainSearchException.class,
                () -> trainService.searchTrains(
                        "HWH", "HWH", journeyDate));

        assertEquals(
                "Source and destination stations cannot be the same.",
                exception.getMessage());

        verifyNoInteractions(provider);
    }
}