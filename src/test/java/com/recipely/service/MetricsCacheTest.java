package com.recipely.service;

import java.time.Instant;
import java.util.Map;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class MetricsCacheTest {
    @Test
    void cachePublishesAnImmutableSnapshot() {
        MetricsCache cache = new MetricsCache();
        cache.replace(Map.of("approved", 3L, "users", 2L));

        Map<String, Long> snapshot = cache.snapshot();

        assertEquals(3L, snapshot.get("approved"));
        assertThrows(UnsupportedOperationException.class, () -> snapshot.put("approved", 4L));
        assertTrue(cache.getRefreshedAt().isAfter(Instant.EPOCH));
    }
}
