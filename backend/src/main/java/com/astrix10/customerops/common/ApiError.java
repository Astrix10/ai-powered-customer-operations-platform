package com.astrix10.customerops.common;

import java.time.Instant;
import java.util.Map;

/** Consistent error payload returned by the REST API. */
public record ApiError(Instant timestamp, int status, String error,
                       String message, String path, Map<String, String> validationErrors) {
}
