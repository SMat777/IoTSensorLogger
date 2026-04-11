package dk.smat.sensor.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import dk.smat.sensor.model.SensorReading;
import dk.smat.sensor.service.SensorReadingService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDateTime;
import java.util.List;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(SensorReadingController.class)
class SensorReadingControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockitoBean
    private SensorReadingService service;

    private SensorReading sampleReading() {
        return new SensorReading("meter-042", 21.4, "°C", LocalDateTime.of(2026, 4, 10, 12, 0));
    }

    @Test
    void POST_readings_returns201() throws Exception {
        SensorReading reading = sampleReading();
        when(service.save(any())).thenReturn(reading);

        mockMvc.perform(post("/readings")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(reading)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.deviceId").value("meter-042"))
                .andExpect(jsonPath("$.value").value(21.4));
    }

    @Test
    void GET_readings_returns200AndList() throws Exception {
        when(service.getAll()).thenReturn(List.of(sampleReading()));

        mockMvc.perform(get("/readings"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].unit").value("°C"));
    }

    @Test
    void GET_readings_deviceId_returns200() throws Exception {
        when(service.getByDevice("meter-042")).thenReturn(List.of(sampleReading()));

        mockMvc.perform(get("/readings/meter-042"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].value").value(21.4));
    }

    @Test
    void GET_readings_deviceId_unknownDevice_returnsEmptyList() throws Exception {
        when(service.getByDevice("ukendt")).thenReturn(List.of());

        mockMvc.perform(get("/readings/ukendt"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").isEmpty());
    }

    @Test
    void GET_readings_deviceId_latest_returns200() throws Exception {
        when(service.getLatest("meter-042")).thenReturn(sampleReading());

        mockMvc.perform(get("/readings/meter-042/latest"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.deviceId").value("meter-042"));
    }

    @Test
    void GET_readings_deviceId_latest_unknownDevice_returns404() throws Exception {
        when(service.getLatest("ukendt")).thenThrow(new IllegalArgumentException("Ingen data for enhed: ukendt"));

        mockMvc.perform(get("/readings/ukendt/latest"))
                .andExpect(status().isNotFound());
    }
}
