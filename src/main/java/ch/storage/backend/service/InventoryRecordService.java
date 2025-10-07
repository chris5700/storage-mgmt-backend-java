package ch.storage.backend.service;

import ch.storage.backend.model.InventoryRecord;
import ch.storage.backend.model.Item;
import ch.storage.backend.repository.InventoryRecordRepository;
import ch.storage.backend.repository.ItemRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class InventoryRecordService {

    private final InventoryRecordRepository records;
    private final ItemRepository items;

    public InventoryRecordService(InventoryRecordRepository records, ItemRepository items) {
        this.records = records;
        this.items = items;
    }

    public Page<InventoryRecord> findByItem(Long itemId, Pageable pageable) {
        return records.findByItemId(itemId, pageable);
    }

    public Optional<InventoryRecord> findOne(Long id) {
        return records.findById(id);
    }

    public Optional<Item> findItem(Long itemId) {
        return items.findById(itemId);
    }

    public InventoryRecord save(InventoryRecord rec) {
        return records.save(rec);
    }

    public void delete(Long id) {
        records.deleteById(id);
    }
}
