package seminars.kafka.inbox;

import lombok.experimental.UtilityClass;
import org.apache.kafka.clients.consumer.ConsumerRecord;
import seminars.kafka.SatelliteEvent;

import java.nio.charset.StandardCharsets;
import java.time.LocalDateTime;
import java.util.UUID;

@UtilityClass
public class InboxUtils {
    public InboxEvent createInboxEvent(SatelliteEvent satelliteEvent) {
        return InboxEvent.builder()
                .eventId(generateStableEventId(satelliteEvent))
                .aggregateId(satelliteEvent.satelliteId())
                .eventType(satelliteEvent.eventType().name())
                .processedAt(LocalDateTime.now())
                .build();
    }

    public UUID generateStableEventId(SatelliteEvent satelliteEvent) {
        String key = satelliteEvent.satelliteId() + ":" +
                satelliteEvent.eventType() + ":" +
                satelliteEvent.timestamp();
        return UUID.nameUUIDFromBytes(key.getBytes(StandardCharsets.UTF_8));
    }
}
