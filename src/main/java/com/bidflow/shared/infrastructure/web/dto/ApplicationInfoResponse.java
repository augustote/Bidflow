package com.bidflow.shared.infrastructure.web.dto;

public record ApplicationInfoResponse (
    String name,
    String version,
    String description,
    String status
) {}