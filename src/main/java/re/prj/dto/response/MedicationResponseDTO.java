package re.prj.dto.response;


import lombok.Builder;
import lombok.Data;
import re.prj.entity.MedicationStatus;

@Data
@Builder
public class MedicationResponseDTO {

    private Long id;

    private String name;

    private String manufacturer;

    private Double price;

    private MedicationStatus status;
}
