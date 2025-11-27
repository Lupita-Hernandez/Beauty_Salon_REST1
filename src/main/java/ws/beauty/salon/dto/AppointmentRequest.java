package ws.beauty.salon.dto;

import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class AppointmentRequest {

    @NotNull(message = "Appointment date and time are required")
    @FutureOrPresent(message = "Appointment date must be in the future or present")
    @JsonProperty("appointment_datetime")
    private LocalDateTime appointmentDatetime;

    @NotNull(message = "Client ID is required")
    @JsonProperty("id_client")
    private Integer idClient;

    @JsonProperty("id_stylist")
    private Integer idStylist;

    @JsonProperty("id_service")
    private Integer idService;

    @JsonProperty("status")
    private String status;
}
