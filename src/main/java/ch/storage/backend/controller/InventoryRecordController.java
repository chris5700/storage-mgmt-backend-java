package ch.storage.backend.controller;

import ch.storage.backend.controller.dto.InventoryRecordRequest;
import ch.storage.backend.model.InventoryRecord;
import ch.storage.backend.service.InventoryRecordService;
import jakarta.validation.Valid;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.data.web.SortDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;

@RestController
@RequestMapping("/items/{itemId}/records")
public class InventoryRecordController {

    private final InventoryRecordService service;

    public InventoryRecordController(InventoryRecordService service) {
        this.service = service;
    }

    @GetMapping
    public Page<InventoryRecord> list(@PathVariable Long itemId, @ParameterObject
    @PageableDefault(size = 20)
    @SortDefault.SortDefaults({
            @SortDefault(sort = "name", direction = Sort.Direction.ASC)
    }) Pageable pageable) {
        return service.findByItem(itemId, pageable);
    }

    @PostMapping
    public ResponseEntity<InventoryRecord> create(@PathVariable Long itemId,
                                                  @Valid @RequestBody InventoryRecordRequest req) {
        return service.findItem(itemId)
                .map(item -> {
                    InventoryRecord rec = new InventoryRecord();
                    rec.setItem(item);
                    rec.setDate(req.date());
                    rec.setQuantity(req.quantity());
                    rec.setComment(req.comment());
                    InventoryRecord saved = service.save(rec);
                    return ResponseEntity.created(URI.create("/items/" + itemId + "/records/" + saved.getId()))
                            .body(saved);
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/{id}")
    public ResponseEntity<InventoryRecord> one(@PathVariable Long itemId, @PathVariable Long id) {
        return service.findOne(id)
                .filter(r -> r.getItem().getId().equals(itemId))
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<InventoryRecord> update(@PathVariable Long itemId,
                                                  @PathVariable Long id,
                                                  @Valid @RequestBody InventoryRecordRequest req) {
        return service.findOne(id)
                .filter(r -> r.getItem().getId().equals(itemId))
                .map(existing -> {
                    existing.setDate(req.date());
                    existing.setQuantity(req.quantity());
                    existing.setComment(req.comment());
                    return ResponseEntity.ok(service.save(existing));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long itemId, @PathVariable Long id) {
        return service.findOne(id)
                .filter(r -> r.getItem().getId().equals(itemId))
                .map(r -> {
                    service.delete(id);
                    return ResponseEntity.noContent().<Void>build();
                })
                .orElseGet(() -> ResponseEntity.notFound().build());
    }
}
