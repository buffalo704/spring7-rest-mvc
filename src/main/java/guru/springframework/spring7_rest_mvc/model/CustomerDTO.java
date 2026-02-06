package guru.springframework.spring7_rest_mvc.model;

import java.time.LocalDateTime;
import java.util.UUID;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import tools.jackson.databind.annotation.JsonDeserialize;

@JsonDeserialize(builder = CustomerDTO.CustomerDTOBuilder.class)
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Data
public class CustomerDTO {
    @JsonProperty("id")
    private UUID id;

    @JsonProperty("name")
    private String customerName;

    @JsonProperty("version")
    private Integer version;
    private LocalDateTime createdDate;
    private LocalDateTime updateDate;
}
