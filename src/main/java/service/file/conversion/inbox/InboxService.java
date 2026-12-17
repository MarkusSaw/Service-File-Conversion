package service.file.conversion.inbox;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class InboxService {

    private final InboxMessageRepository inboxMessageRepository;

    @Transactional
    public boolean tryClaim(String eventId, String consumerGroup) {
        int inserted = inboxMessageRepository.insertIfAbsent(eventId, consumerGroup);
        return inserted == 1;
    }
}