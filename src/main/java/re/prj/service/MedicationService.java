package re.prj.service;


import org.springframework.data.domain.Page;
import re.prj.dto.request.MedicationPatchDTO;
import re.prj.dto.request.MedicationRequestDTO;
import re.prj.dto.response.MedicationResponseDTO;

public interface MedicationService {

    MedicationResponseDTO create(MedicationRequestDTO dto);

    Page<MedicationResponseDTO> getAll(
            String keyword,
            int page,
            int size
    );

    MedicationResponseDTO update(
            Long id,
            MedicationRequestDTO dto
    );

    MedicationResponseDTO patchUpdate(
            Long id,
            MedicationPatchDTO dto
    );

    void delete(Long id);
}
