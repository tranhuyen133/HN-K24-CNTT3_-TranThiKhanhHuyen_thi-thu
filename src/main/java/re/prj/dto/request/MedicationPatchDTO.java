package re.prj.dto.request;


import jakarta.validation.constraints.Positive;
import lombok.Data;
import re.prj.entity.MedicationStatus;

@Data
public class MedicationPatchDTO {

    private String name;

    private String manufacturer;

    @Positive(message = "Price must be greater than 0")
    private Double price;

    private MedicationStatus status;
}
