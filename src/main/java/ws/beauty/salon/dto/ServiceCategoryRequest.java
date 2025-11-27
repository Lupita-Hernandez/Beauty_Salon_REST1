package ws.beauty.salon.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class ServiceCategoryRequest {

    @NotBlank(message = "Category name is required")
    @JsonProperty("category_name")
    private String categoryName;

    @JsonProperty("description")
    private String description;
}
