package dk.smat.sensor.service;

import dk.smat.sensor.model.SensorReading;
import dk.smat.sensor.repository.SensorReadingRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class SensorReadingService {

    private final SensorReadingRepository repository;

    public SensorReadingService(SensorReadingRepository repository) {
        this.repository = repository;
    }

    /** Gemmer aflæsning. Sætter timestamp til nu hvis det mangler. */
    public SensorReading save(SensorReading reading) {
        if (reading.getTimestamp() == null) {
            reading.setTimestamp(LocalDateTime.now());
        }
        return repository.save(reading);
    }

    /** Returnerer alle aflæsninger på tværs af enheder. */
    public List<SensorReading> getAll() {
        return repository.findAll();
    }

    /** Returnerer historik for én enhed, nyeste først. */
    public List<SensorReading> getByDevice(String deviceId) {
        return repository.findByDeviceIdOrderByTimestampDesc(deviceId);
    }

    /** Returnerer seneste aflæsning for én enhed – kaster exception hvis ingen data. */
    public SensorReading getLatest(String deviceId) {
        return repository.findTopByDeviceIdOrderByTimestampDesc(deviceId)
                .orElseThrow(() -> new IllegalArgumentException("Ingen data for enhed: " + deviceId));
    }
}
