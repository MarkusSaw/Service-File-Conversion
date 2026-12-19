package service.file.conversion.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name = "inbox_message")
@Getter
@NoArgsConstructor
public class InboxMessage {

    @Id
    @Column(name = "event_id")
    private String eventId;

    @Column(name = "consumer_group", nullable = false)
    private String consumerGroup;

    @CreationTimestamp
    @Column(name = "processed_at", nullable = false)
    private LocalDateTime processedAt;

    public InboxMessage(String eventId, String consumerGroup) {
        this.eventId = eventId;
        this.consumerGroup = consumerGroup;
    }
}