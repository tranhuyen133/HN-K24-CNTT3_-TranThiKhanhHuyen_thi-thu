package re.prj.dto.request;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import lombok.Data;
import re.prj.entity.MedicationStatus;

@Data
public class MedicationRequestDTO {

    @NotBlank(message = "Name must not be blank")
    private String name;

    @NotBlank(message = "Manufacturer must not be blank")
    private String manufacturer;

    @Positive(message = "Price must be greater than 0")
    private Double price;

    private MedicationStatus status;
}
