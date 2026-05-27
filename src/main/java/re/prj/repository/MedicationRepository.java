package re.prj.repository;


import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import re.prj.entity.Medication;

public interface MedicationRepository extends JpaRepository<Medication, Long> {

    Page<Medication> findByIsDeletedFalseAndNameContainingIgnoreCaseOrManufacturerContainingIgnoreCase(
            String name,
            String manufacturer,
            Pageable pageable
    );
}