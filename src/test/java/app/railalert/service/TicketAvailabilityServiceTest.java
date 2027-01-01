package app.railalert.service;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import app.railalert.dto.TicketAvailabilityResponse;
import app.railalert.exception.InvalidTicketAvailabilityException;
import app.railalert.model.AvailabilityStatus;
import app.railalert.model.BookingQuota;
import app.railalert.model.DataSourceType;
import app.railalert.model.TicketAvailability;
import app.railalert.model.TravelClass;
import app.railalert.provider.RailwayDataProvider;

class TicketAvailabilityServiceTest {

    private RailwayDataProvider provider;
    private TicketAvailabilityService service;
    private LocalDate journeyDate;

    @BeforeEach
    void setUp() {
        provider = mock(RailwayDataProvider.class);
        service = new TicketAvailabilityService(provider);
        journeyDate = LocalDate.now(
                ZoneId.of("Asia/Kolkata")).plusDays(1);
    }
    
    @Test
    void shouldReturnAvailableTickets() {
        TicketAvailability availability = new TicketAvailability(
                "90001", "HWH", "NDLS", journeyDate,
                TravelClass.SLEEPER,
                BookingQuota.GENERAL,
                AvailabilityStatus.AVAILABLE,
                24
        );

        when(provider.getTicketAvailability(
                "90001", "HWH", "NDLS", journeyDate,
                TravelClass.SLEEPER,
                BookingQuota.GENERAL
        )).thenReturn(Optional.of(availability));

        when(provider.getDataSourceType())
                .thenReturn(DataSourceType.SIMULATED);

        TicketAvailabilityResponse response =
                service.getTicketAvailability(
                        "90001", "HWH", "NDLS", journeyDate,
                        TravelClass.SLEEPER,
                        BookingQuota.GENERAL
                );

        assertEquals(DataSourceType.SIMULATED, response.getDataSource());
        assertEquals(AvailabilityStatus.AVAILABLE,
                response.getAvailability().getStatus());
        assertEquals(24, response.getAvailability().getCount());
    }
    
    @Test
    void shouldReturnUnknownWhenAvailabilityIsMissing() {
        when(provider.getTicketAvailability(
                "90001", "HWH", "NDLS", journeyDate,
                TravelClass.FIRST_AC,
                BookingQuota.GENERAL
        )).thenReturn(Optional.empty());

        when(provider.getDataSourceType())
                .thenReturn(DataSourceType.SIMULATED);

        TicketAvailabilityResponse response =
                service.getTicketAvailability(
                        "90001", "HWH", "NDLS", journeyDate,
                        TravelClass.FIRST_AC,
                        BookingQuota.GENERAL
                );

        assertEquals(DataSourceType.SIMULATED, response.getDataSource());

        assertEquals(AvailabilityStatus.UNKNOWN,
                response.getAvailability().getStatus());

        assertNull(response.getAvailability().getCount());
    }
    
    @Test
    void shouldNormalizeInputBeforeCallingProvider() {
    	when(provider.getTicketAvailability(
                "90001", "HWH", "NDLS", journeyDate,
                TravelClass.SLEEPER,
                BookingQuota.GENERAL
        )).thenReturn(Optional.empty());

        when(provider.getDataSourceType())
                .thenReturn(DataSourceType.SIMULATED);

        TicketAvailabilityResponse response =
                service.getTicketAvailability(
                        " 90001 ", " hwh ", " ndls ", journeyDate,
                        TravelClass.SLEEPER,
                        BookingQuota.GENERAL
                );

        assertEquals(DataSourceType.SIMULATED, response.getDataSource());

        assertEquals(AvailabilityStatus.UNKNOWN,
                response.getAvailability().getStatus());

        assertNull(response.getAvailability().getCount());
        
        verify(provider).getTicketAvailability(
                "90001", "HWH", "NDLS", journeyDate,
                TravelClass.SLEEPER,
                BookingQuota.GENERAL
        );
    }
    
    @Test
    void shouldRejectInvalidTrainNumber() {

        InvalidTicketAvailabilityException exception = assertThrows(
                InvalidTicketAvailabilityException.class,
                () -> service.getTicketAvailability(
                        "1234", "HWH", "NDLS", journeyDate,
                        TravelClass.SLEEPER,
                        BookingQuota.GENERAL
                )
        );

        assertEquals(
                "Train number must contain exactly five digits.",
                exception.getMessage()
        );

        verifyNoInteractions(provider);
    }
    
    @Test
    void shouldRejectMissingTrainNumber() {
        InvalidTicketAvailabilityException exception = assertThrows(
                InvalidTicketAvailabilityException.class,
                () -> service.getTicketAvailability(
                        "", "HWH", "NDLS", journeyDate,
                        TravelClass.SLEEPER,
                        BookingQuota.GENERAL
                )
        );

        assertEquals(
                "Train number is required.",
                exception.getMessage()
        );

        verifyNoInteractions(provider);
    }
    
    @Test
    void shouldRejectMissingSource() {
        InvalidTicketAvailabilityException exception = assertThrows(
                InvalidTicketAvailabilityException.class,
                () -> service.getTicketAvailability(
                        "12345", "", "NDLS", journeyDate,
                        TravelClass.SLEEPER,
                        BookingQuota.GENERAL
                )
        );

        assertEquals(
                "Source station is required.",
                exception.getMessage()
        );

        verifyNoInteractions(provider);
    }
    
    @Test
    void shouldRejectMissingDestination() {
        InvalidTicketAvailabilityException exception = assertThrows(
                InvalidTicketAvailabilityException.class,
                () -> service.getTicketAvailability(
                        "12345", "HWH", "", journeyDate,
                        TravelClass.SLEEPER,
                        BookingQuota.GENERAL
                )
        );

        assertEquals(
                "Destination station is required.",
                exception.getMessage()
        );

        verifyNoInteractions(provider);
    }
    
    @Test
    void shouldRejectSameStations() {
        InvalidTicketAvailabilityException exception = assertThrows(
                InvalidTicketAvailabilityException.class,
                () -> service.getTicketAvailability(
                        "12345", "HWH", "HWH", journeyDate,
                        TravelClass.SLEEPER,
                        BookingQuota.GENERAL
                )
        );

        assertEquals(
                "Source and destination stations cannot be the same.",
                exception.getMessage()
        );

        verifyNoInteractions(provider);
    }
    
    @Test
    void shouldRejectMissingJourneyDate() {
        InvalidTicketAvailabilityException exception = assertThrows(
                InvalidTicketAvailabilityException.class,
                () -> service.getTicketAvailability(
                        "12345", "HWH", "NDLS", null,
                        TravelClass.SLEEPER,
                        BookingQuota.GENERAL
                )
        );

        assertEquals(
                "Journey date is required.",
                exception.getMessage()
        );

        verifyNoInteractions(provider);
    }
    
    @Test
    void shouldRejectPastJourneyDate() {
        InvalidTicketAvailabilityException exception = assertThrows(
                InvalidTicketAvailabilityException.class,
                () -> service.getTicketAvailability(
                        "12345", "HWH", "NDLS", journeyDate.minusDays(2),
                        TravelClass.SLEEPER,
                        BookingQuota.GENERAL
                )
        );

        assertEquals(
                "Journey date cannot be in the past.",
                exception.getMessage()
        );

        verifyNoInteractions(provider);
    }
    
    @Test
    void shouldRejectMissingTravelClass() {
        InvalidTicketAvailabilityException exception = assertThrows(
                InvalidTicketAvailabilityException.class,
                () -> service.getTicketAvailability(
                        "12345", "HWH", "NDLS", journeyDate,
                        null,
                        BookingQuota.GENERAL
                )
        );

        assertEquals(
                "Travel class is required.",
                exception.getMessage()
        );

        verifyNoInteractions(provider);
    }
    
    @Test
    void shouldRejectMissingQuota() {
        InvalidTicketAvailabilityException exception = assertThrows(
                InvalidTicketAvailabilityException.class,
                () -> service.getTicketAvailability(
                        "12345", "HWH", "NDLS", journeyDate,
                        TravelClass.SLEEPER,
                        null
                )
        );

        assertEquals(
                "Booking quota is required.",
                exception.getMessage()
        );

        verifyNoInteractions(provider);
    }
}