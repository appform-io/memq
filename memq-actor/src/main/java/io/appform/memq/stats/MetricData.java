package io.appform.memq.stats;

import com.codahale.metrics.Meter;
import com.codahale.metrics.Timer;
import lombok.Builder;

@Builder
public record MetricData(Meter total, Meter success, Meter failed, Timer timer, Timer queueWait) {
}
