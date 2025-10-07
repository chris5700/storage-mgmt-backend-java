package ch.storage.backend.repository;

import ch.storage.backend.model.InventoryRecord;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InventoryRecordRepository extends JpaRepository<InventoryRecord, Long> {
    Page<InventoryRecord> findByItemId(Long itemId, Pageable pageable);
}
