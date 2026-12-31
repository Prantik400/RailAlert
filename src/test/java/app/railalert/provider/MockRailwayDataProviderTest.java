package app.railalert.provider;

import static org.junit.jupiter.api.Assertions.assertTrue;

import app.railalert.model.AvailabilityStatus;
import app.railalert.model.BookingQuota;
import app.railalert.model.TicketAvailability;
import app.railalert.model.TravelClass;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.time.LocalDate;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;

import app.railalert.model.TrainJourney;

class MockRailwayDataProviderTest {
	
	private RailwayDataProvider provider;
	
	@BeforeEach
	void setUp() {
	    provider = new MockRailwayDataProvider();
	}
	
	@Test
	void shouldReturnAvailableTickets() {

	    TicketAvailability result = provider.getTicketAvailability(
	            "90001", "HWH", "NDLS",
	            LocalDate.of(2027, 1, 5),
	            TravelClass.SLEEPER,
	            BookingQuota.GENERAL
	    ).orElseThrow();

	    assertEquals(AvailabilityStatus.AVAILABLE, result.getStatus());
	    assertEquals(24, result.getCount());
	}
	
    @Test
    void shouldReturnTwoMatchingTrains() {

        List<TrainJourney> trains = provider.searchTrains(
                "HWH", "NDLS", LocalDate.of(2027, 1, 5));

        assertEquals(2, trains.size());
    }
    
    @Test
    void shouldReturnOneMatchingTrain() {

        List<TrainJourney> trains = provider.searchTrains(
                "HWH", "SMVT", LocalDate.of(2027, 1, 5));

        assertEquals(1, trains.size());
        assertEquals("90003", trains.get(0).getTrainNumber());
    }
    
    @Test
    void shouldReturnEmptyListForUnmatchedRoute() {

        List<TrainJourney> trains = provider.searchTrains(
                "HWH", "CSMT", LocalDate.of(2027, 1, 5));

        assertEquals(0, trains.size());
    }
    
    @Test
    void shouldReturnRacTickets() {

        TicketAvailability result = provider.getTicketAvailability(
                "90001", "HWH", "NDLS",
                LocalDate.of(2027, 1, 5),
                TravelClass.AC_3_TIER,
                BookingQuota.GENERAL
        ).orElseThrow();

        assertEquals(AvailabilityStatus.RAC, result.getStatus());
        assertEquals(8, result.getCount());
    }

    @Test
    void shouldReturnTatkalWaitlist() {

        TicketAvailability result = provider.getTicketAvailability(
                "90001", "HWH", "NDLS",
                LocalDate.of(2027, 1, 5),
                TravelClass.AC_3_TIER,
                BookingQuota.TATKAL
        ).orElseThrow();

        assertEquals(AvailabilityStatus.WAITLIST, result.getStatus());
        assertEquals(5, result.getCount());
    }

    @Test
    void shouldReturnEmptyForUnsupportedClass() {

        assertTrue(provider.getTicketAvailability(
                "90001", "HWH", "NDLS",
                LocalDate.of(2027, 1, 5),
                TravelClass.FIRST_AC,
                BookingQuota.GENERAL
        ).isEmpty());
    }

    @Test
    void shouldReturnEmptyForIncorrectRoute() {

        assertTrue(provider.getTicketAvailability(
                "90001", "HWH", "SMVT",
                LocalDate.of(2027, 1, 5),
                TravelClass.SLEEPER,
                BookingQuota.GENERAL
        ).isEmpty());
    }
}