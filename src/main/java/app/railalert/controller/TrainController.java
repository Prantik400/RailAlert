package app.railalert.controller;

import java.time.LocalDate;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import app.railalert.dto.TrainSearchResponse;
import app.railalert.service.TrainService;

@RestController
@RequestMapping("/api/v1/trains")
public class TrainController {

    private final TrainService trainService;

    public TrainController(TrainService trainService) {
        this.trainService = trainService;
    }

    @GetMapping
    public TrainSearchResponse searchTrains(
            @RequestParam("source") String sourceCode,
            @RequestParam("destination") String destinationCode,
            @RequestParam("date")
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
            LocalDate journeyDate) {

        return trainService.searchTrains(
                sourceCode, destinationCode, journeyDate);
    }
}