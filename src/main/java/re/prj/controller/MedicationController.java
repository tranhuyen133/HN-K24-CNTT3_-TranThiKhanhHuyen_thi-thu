package re.prj.controller;


import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;
import re.prj.dto.request.MedicationPatchDTO;
import re.prj.dto.request.MedicationRequestDTO;
import re.prj.dto.response.MedicationResponseDTO;
import re.prj.service.MedicationService;

@RestController
@RequestMapping("/api/v1/medications")
@RequiredArgsConstructor
public class MedicationController {

    private final MedicationService service;

    @PostMapping
    public MedicationResponseDTO create(
            @Valid @RequestBody MedicationRequestDTO dto
    ) {
        return service.create(dto);
    }

    @GetMapping
    public Page<MedicationResponseDTO> getAll(
            @RequestParam(defaultValue = "") String keyword,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size
    ) {
        return service.getAll(keyword, page, size);
    }

    @PutMapping("/{id}")
    public MedicationResponseDTO update(
            @PathVariable Long id,
            @Valid @RequestBody MedicationRequestDTO dto
    ) {
        return service.update(id, dto);
    }

    @PatchMapping("/{id}")
    public MedicationResponseDTO patchUpdate(
            @PathVariable Long id,
            @Valid @RequestBody MedicationPatchDTO dto
    ) {
        return service.patchUpdate(id, dto);
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {

        service.delete(id);

        return "Deleted successfully";
    }
}