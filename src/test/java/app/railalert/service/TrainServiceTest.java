package app.railalert.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import app.railalert.model.TravelClass;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verifyNoInteractions;

import java.time.LocalDate;
import java.time.ZoneId;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import app.railalert.exception.InvalidTrainSearchException;
import app.railalert.provider.RailwayDataProvider;

import static org.mockito.Mockito.when;
import static org.mockito.Mockito.verify;

import java.util.List;

import app.railalert.dto.TrainSearchResponse;
import app.railalert.model.DataSourceType;
import app.railalert.model.TrainJourney;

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
    
    @Test
    void shouldRejectEmptySource() {

        LocalDate journeyDate =
                LocalDate.now(ZoneId.of("Asia/Kolkata")).plusDays(1);

        InvalidTrainSearchException exception = assertThrows(
                InvalidTrainSearchException.class,
                () -> trainService.searchTrains(
                        "", "NDLS", journeyDate));

        assertEquals(
                "Source station is required.",
                exception.getMessage());

        verifyNoInteractions(provider);
    }
    
    @Test
    void shouldRejectEmptyDestination() {

        LocalDate journeyDate =
                LocalDate.now(ZoneId.of("Asia/Kolkata")).plusDays(1);

        InvalidTrainSearchException exception = assertThrows(
                InvalidTrainSearchException.class,
                () -> trainService.searchTrains(
                        "HWH", "", journeyDate));

        assertEquals(
                "Destination station is required.",
                exception.getMessage());

        verifyNoInteractions(provider);
    }
    
    @Test
    void shouldRejectPastJourneyDate() {

        LocalDate journeyDate =
                LocalDate.now(ZoneId.of("Asia/Kolkata")).minusDays(1);

        InvalidTrainSearchException exception = assertThrows(
                InvalidTrainSearchException.class,
                () -> trainService.searchTrains(
                        "HWH", "NDLS", journeyDate));

        assertEquals(
                "Journey date cannot be in the past.",
                exception.getMessage());

        verifyNoInteractions(provider);
    }
    
    @Test
    void shouldRejectMissingJourneyDate() {

        LocalDate journeyDate =
                null;

        InvalidTrainSearchException exception = assertThrows(
                InvalidTrainSearchException.class,
                () -> trainService.searchTrains(
                        "HWH", "NDLS", journeyDate));

        assertEquals(
                "Journey date is required.",
                exception.getMessage());

        verifyNoInteractions(provider);
    }
    
    @Test
    void shouldReturnMatchingTrainsForValidSearch() {

        LocalDate journeyDate =
                LocalDate.now(ZoneId.of("Asia/Kolkata")).plusDays(1);

        TrainJourney train = new TrainJourney(
                "90003",
                "Demo Mail",
                "HWH",
                "SMVT",
                journeyDate.atTime(20, 0),
                journeyDate.plusDays(2).atTime(6, 0),
                List.of(
                        TravelClass.SLEEPER,
                        TravelClass.AC_3_TIER_ECONOMY,
                        TravelClass.AC_3_TIER
                		)
        		);

        when(provider.searchTrains("HWH", "SMVT", journeyDate))
                .thenReturn(List.of(train));

        when(provider.getDataSourceType())
                .thenReturn(DataSourceType.SIMULATED);

        TrainSearchResponse response = trainService.searchTrains(
                "HWH", "SMVT", journeyDate);

        assertEquals(1, response.getCount());

        assertEquals(DataSourceType.SIMULATED,
                response.getDataSource());

        assertEquals("90003",
                response.getTrains().get(0).getTrainNumber());
        
        assertEquals(
        	    List.of(
        	        TravelClass.SLEEPER,
        	        TravelClass.AC_3_TIER_ECONOMY,
        	        TravelClass.AC_3_TIER
        	    ),
        	    response.getTrains().get(0).getSupportedClasses()
        	);

        verify(provider).searchTrains("HWH", "SMVT", journeyDate);

        verify(provider).getDataSourceType();
    }
}