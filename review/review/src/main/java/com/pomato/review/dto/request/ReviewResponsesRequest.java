package com.pomato.review.dto.request;
import java.util.UUID;
public record ReviewResponsesRequest(
    UUID reviewId,
UUID restaurantId,
UUID respondedBy,
String responseText
) {}
