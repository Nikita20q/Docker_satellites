package seminars.kafka;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import seminars.kafka.inbox.InboxService;
import seminars.kafka.inbox.InboxUtils;
import seminars.services.SatelliteRepository;

@RequiredArgsConstructor
@Slf4j
@Component
public class SatelliteEventListener {
    private static final String TOPIC = "satellite-events";
    private final SatelliteRepository satelliteRepository;
    private final InboxService inboxService;

    @Transactional
    @KafkaListener(topics = TOPIC, groupId = "telemetry-service-group")
    public void handleSatelliteEvent(ConsumerRecord<String, SatelliteEvent> record) {
        try {
            SatelliteEvent event = record.value();
            log.info("Received satellite event {}", event);

            if (inboxService.existsByEventId(InboxUtils.generateStableEventId(event))) {
                log.debug("Событие {} уже обработано, пропускаем", event);
                return;
            }

            switch (event.eventType()) {
                case CREATED -> satelliteRepository.add(event.satelliteId());
                case DELETED -> satelliteRepository.remove(event.satelliteId());
            }
            inboxService.saveToInbox(InboxUtils.createInboxEvent(event));
        } catch (Exception e) {
            log.error("Error while processing Satellite event", e);
        }
    }

}
