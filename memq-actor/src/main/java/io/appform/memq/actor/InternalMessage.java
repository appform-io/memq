package io.appform.memq.actor;

import lombok.Value;

import java.util.Map;

record InternalMessage<M extends Message>(
        String id,
        long validTill,
        long publishedAt,
        long publishedAtNanos,
        Map<String, Object> headers,
        M message) {
}
