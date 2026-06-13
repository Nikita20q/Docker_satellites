package seminars.kafka.inbox;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.UUID;

@RequiredArgsConstructor
@Service
public class InboxService {
    private final InboxEventRepository inboxEventRepository;

    public void saveToInbox(InboxEvent inboxEvent) {
        inboxEventRepository.save(inboxEvent);
    }

    public boolean existsByEventId(UUID eventId) {
        return inboxEventRepository.existsByEventId(eventId);
    }
}
