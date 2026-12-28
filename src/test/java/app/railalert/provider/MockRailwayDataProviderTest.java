package app.railalert.provider;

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
}