package com.todoApp.todoService.enums;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Allowed values: LOW, MEDIUM, HIGH")
public enum Priority {
    HIGH,
    MEDIUM,
    LOW
}