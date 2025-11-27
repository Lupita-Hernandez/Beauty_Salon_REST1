package ws.beauty.salon.dto;

import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class AppointmentResponse {

    @JsonProperty("id")
    private Integer id;

    @JsonProperty("appointment_datetime")
    private LocalDateTime appointmentDatetime;

    @JsonProperty("status")
    private String status;

    @JsonProperty("id_client")
    private Integer idClient;

    @JsonProperty("id_stylist")
    private Integer idStylist;

    @JsonProperty("id_service")
    private Integer idService;
}
