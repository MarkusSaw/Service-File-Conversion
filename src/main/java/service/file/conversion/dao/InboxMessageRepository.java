package service.file.conversion.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import service.file.conversion.model.InboxMessage;

public interface InboxMessageRepository extends JpaRepository<InboxMessage, String> {

    @Modifying
    @Query(value = """
            INSERT INTO inbox_message (event_id, consumer_group, processed_at)
            VALUES (:eventId, :consumerGroup, NOW())
            ON CONFLICT (event_id) DO NOTHING
            """, nativeQuery = true)
    int insertIfAbsent(@Param("eventId") String eventId,
                       @Param("consumerGroup") String consumerGroup);
}