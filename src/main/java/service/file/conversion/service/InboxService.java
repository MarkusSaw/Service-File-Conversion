package service.file.conversion.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import service.file.conversion.dao.InboxMessageRepository;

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