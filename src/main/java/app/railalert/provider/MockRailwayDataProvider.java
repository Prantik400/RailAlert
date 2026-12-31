package app.railalert.provider;

import java.time.LocalDate;

import app.railalert.model.AvailabilityStatus;

import app.railalert.model.TravelClass;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Component;

import app.railalert.model.BookingQuota;
import app.railalert.model.DataSourceType;
import app.railalert.model.TicketAvailability;
import app.railalert.model.TrainJourney;

@Component
public class MockRailwayDataProvider implements RailwayDataProvider {

    @Override
    public List<TrainJourney> searchTrains(String sourceCode, String destinationCode, LocalDate journeyDate) {
        List<TrainJourney> trains = List.of(
            new TrainJourney("90001", "Demo Express",
                "HWH", "NDLS",
                journeyDate.atTime(16, 0),
                journeyDate.plusDays(1).atTime(9, 0),
                List.of(
                    TravelClass.SLEEPER,
                    TravelClass.AC_3_TIER,
                    TravelClass.AC_2_TIER
                		)
                ),

            new TrainJourney("90002", "Demo Superfast",
                "HWH", "NDLS",
                journeyDate.atTime(18, 0),
                journeyDate.plusDays(1).atTime(13, 0),
                List.of(
                    TravelClass.AC_3_TIER,
                    TravelClass.AC_2_TIER,
                    TravelClass.FIRST_AC
                    	)
                    ),

            new TrainJourney("90003", "Demo Mail",
                "HWH", "SMVT",
                journeyDate.atTime(20, 0),
                journeyDate.plusDays(2).atTime(6, 0),
                List.of(
                    TravelClass.SLEEPER,
                    TravelClass.AC_3_TIER_ECONOMY,
                    TravelClass.AC_3_TIER
                		)
                )
            );

        List<TrainJourney> matchingTrains = new ArrayList<>();

        for (TrainJourney train : trains) {

            if (train.getSourceCode().equalsIgnoreCase(sourceCode)
                    && train.getDestinationCode()
                            .equalsIgnoreCase(destinationCode)) {

                matchingTrains.add(train);
            }
        }

        return matchingTrains;
    }

	@Override
	public DataSourceType getDataSourceType() {
		return DataSourceType.SIMULATED;
	}

	@Override
	public Optional<TicketAvailability> getTicketAvailability(String trainNumber, String sourceCode,
			String destinationCode, LocalDate journeyDate, TravelClass travelClass, BookingQuota quota) {
		List<TicketAvailability> availabilityRecords = List.of(

			    new TicketAvailability(
			        "90001", "HWH", "NDLS", journeyDate,
			        TravelClass.SLEEPER,
			        BookingQuota.GENERAL,
			        AvailabilityStatus.AVAILABLE,
			        24
			    ),

			    new TicketAvailability(
			        "90001", "HWH", "NDLS", journeyDate,
			        TravelClass.AC_3_TIER,
			        BookingQuota.GENERAL,
			        AvailabilityStatus.RAC,
			        8
			    ),
			    
			    new TicketAvailability(
				    "90001", "HWH", "NDLS", journeyDate,
				    TravelClass.AC_2_TIER,
			        BookingQuota.GENERAL,
	    	        AvailabilityStatus.WAITLIST,
			        12
			    ),
			    
			    new TicketAvailability(
				    "90001", "HWH", "NDLS", journeyDate,
				    TravelClass.AC_3_TIER,
				    BookingQuota.TATKAL,
				    AvailabilityStatus.WAITLIST,
			        5
			    ),
			    
			    new TicketAvailability(
					"90002", "HWH", "NDLS", journeyDate,
					TravelClass.FIRST_AC,
				    BookingQuota.GENERAL,
				    AvailabilityStatus.AVAILABLE,
			        2
			    ),
			    
			    new TicketAvailability(
					"90003", "HWH", "SMVT", journeyDate,
					TravelClass.AC_3_TIER_ECONOMY,
				    BookingQuota.GENERAL,
			        AvailabilityStatus.AVAILABLE,
				    16
			    )
			);
		for (TicketAvailability record : availabilityRecords) {

		    if (record.getTrainNumber().equals(trainNumber)
		            && record.getSourceCode().equalsIgnoreCase(sourceCode)
		            && record.getDestinationCode().equalsIgnoreCase(destinationCode)
		            && record.getJourneyDate().equals(journeyDate)
		            && record.getTravelClass() == travelClass
		            && record.getQuota() == quota) {

		        return Optional.of(record);
		    }
		}

		return Optional.empty();
	}
}