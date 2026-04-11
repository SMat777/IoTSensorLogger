package dk.smat.sensor.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
public class SensorReading {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String deviceId;   // enhedens unikke ID, f.eks. "meter-042"
    private double value;      // målt værdi, f.eks. 21.4
    private String unit;       // enhed, f.eks. "°C", "kWh", "m3"
    private LocalDateTime timestamp;

    public SensorReading() {}

    public SensorReading(String deviceId, double value, String unit, LocalDateTime timestamp) {
        this.deviceId = deviceId;
        this.value = value;
        this.unit = unit;
        this.timestamp = timestamp;
    }

    // Getters og setters

    public Long getId() { return id; }

    public String getDeviceId() { return deviceId; }
    public void setDeviceId(String deviceId) { this.deviceId = deviceId; }

    public double getValue() { return value; }
    public void setValue(double value) { this.value = value; }

    public String getUnit() { return unit; }
    public void setUnit(String unit) { this.unit = unit; }

    public LocalDateTime getTimestamp() { return timestamp; }
    public void setTimestamp(LocalDateTime timestamp) { this.timestamp = timestamp; }
}
