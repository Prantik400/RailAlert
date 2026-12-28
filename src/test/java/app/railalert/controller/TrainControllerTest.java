package app.railalert.controller;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;

import java.time.LocalDate;
import java.time.ZoneId;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import app.railalert.exception.GlobalExceptionHandler;
import app.railalert.provider.MockRailwayDataProvider;
import app.railalert.service.TrainService;

class TrainControllerTest {

    private MockMvc mockMvc;

    @BeforeEach
    void setUp() {

        TrainService trainService =
                new TrainService(new MockRailwayDataProvider());

        mockMvc = MockMvcBuilders
                .standaloneSetup(new TrainController(trainService))
                .setControllerAdvice(new GlobalExceptionHandler())
                .build();
    }

    @Test
    void shouldReturnSuccessfulTrainSearch() throws Exception {

        LocalDate journeyDate =
                LocalDate.now(ZoneId.of("Asia/Kolkata")).plusDays(1);

        mockMvc.perform(get("/api/v1/trains")
                .param("source", "HWH")
                .param("destination", "NDLS")
                .param("date", journeyDate.toString()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.dataSource").value("SIMULATED"))
                .andExpect(jsonPath("$.count").value(2));
    }
    
    @Test
    void shouldReturnBadRequestForSameStations() throws Exception {

        LocalDate journeyDate =
                LocalDate.now(ZoneId.of("Asia/Kolkata")).plusDays(1);

        mockMvc.perform(get("/api/v1/trains")
                .param("source", "HWH")
                .param("destination", "HWH")
                .param("date", journeyDate.toString()))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.status").value(400))
                .andExpect(jsonPath("$.message").value(
                    "Source and destination stations cannot be the same."));
    }
    
    @Test
    void shouldReturnBadRequestForMissingSource() throws Exception {

        LocalDate journeyDate =
                LocalDate.now(ZoneId.of("Asia/Kolkata")).plusDays(1);

        mockMvc.perform(get("/api/v1/trains")
                .param("destination", "NDLS")
                .param("date", journeyDate.toString()))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.status").value(400))
                .andExpect(jsonPath("$.message").value(
                    "Required parameter is missing: source" ));
    }
    
    @Test
    void shouldReturnBadRequestForInvalidDate() throws Exception {


        mockMvc.perform(get("/api/v1/trains")
                .param("source", "HWH")
                .param("destination", "NDLS")
                .param("date", "abc"))

                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.status").value(400))
                .andExpect(jsonPath("$.message").value(
                    "Invalid date format. Use yyyy-MM-dd."));
    }
}