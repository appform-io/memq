package io.appform.memq.stats;

import lombok.Builder;

@Builder
public record MetricKeyData(String actorName, String operation) {
}
