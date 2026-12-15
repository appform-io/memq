package io.appform.memq.observer;

import lombok.AllArgsConstructor;
import lombok.Value;

@Value
@AllArgsConstructor
public class ObserverMessageMeta {
    String id;
    long validTill;
    long publishedAt; //Wall-clock publish time in epoch millis.
    long publishedAtNanos; // Monotonic publish time, meaningful for computing elapsed durations
}
