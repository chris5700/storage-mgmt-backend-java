package ch.storage.backend.controller.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

public record InventoryRecordRequest(
        @NotNull LocalDate date,
        @Min(0) int quantity,
        String comment
) {
}
