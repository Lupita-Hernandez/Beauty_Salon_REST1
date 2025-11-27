package ws.beauty.salon.dto;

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
public class ServiceCategoryResponse {

    @JsonProperty("id")
    private Integer id;

    @JsonProperty("category_name")
    private String categoryName;

    @JsonProperty("description")
    private String description;
}
