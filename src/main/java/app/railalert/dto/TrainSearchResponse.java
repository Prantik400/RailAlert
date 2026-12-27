package app.railalert.dto;

import java.util.List;

import app.railalert.model.DataSourceType;
import app.railalert.model.TrainJourney;

public class TrainSearchResponse {
	private final DataSourceType dataSource;
	private final List<TrainJourney> trains;
	public TrainSearchResponse(DataSourceType dataSource, List<TrainJourney> trains) {
		this.dataSource = dataSource;
		this.trains = List.copyOf(trains);
	}
	public DataSourceType getDataSource() {
		return dataSource;
	}
	public List<TrainJourney> getTrains() {
		return trains;
	}
	public int getCount() {
	    return trains.size();
	}
}
