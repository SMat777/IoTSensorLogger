package dk.smat.sensor.controller;

import dk.smat.sensor.model.SensorReading;
import dk.smat.sensor.service.SensorReadingService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/readings")
@Tag(name = "Sensor Readings", description = "Modtag og hent IoT-sensordata")
public class SensorReadingController {

    private final SensorReadingService service;

    public SensorReadingController(SensorReadingService service) {
        this.service = service;
    }

    @PostMapping
    @Operation(summary = "Gem ny aflæsning fra en enhed")
    public ResponseEntity<SensorReading> save(@RequestBody SensorReading reading) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.save(reading));
    }

    @GetMapping
    @Operation(summary = "Hent alle aflæsninger")
    public List<SensorReading> getAll() {
        return service.getAll();
    }

    @GetMapping("/{deviceId}")
    @Operation(summary = "Hent historik for én enhed")
    public List<SensorReading> getByDevice(@PathVariable String deviceId) {
        return service.getByDevice(deviceId);
    }

    @GetMapping("/{deviceId}/latest")
    @Operation(summary = "Hent seneste aflæsning for én enhed")
    public ResponseEntity<SensorReading> getLatest(@PathVariable String deviceId) {
        try {
            return ResponseEntity.ok(service.getLatest(deviceId));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.notFound().build();
        }
    }
}
