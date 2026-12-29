package com.pomato.catalog.dto.request;
import java.util.UUID;
public record ItemImagesRequest(
    UUID itemId,
String imageUrl,
Integer displayOrder,
Boolean isPrimary
) {}
