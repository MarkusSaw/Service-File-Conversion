package service.file.conversion.kafka;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import service.file.conversion.exception.FileProcessingException;
import service.file.conversion.service.InboxService;
import service.file.conversion.service.FileProcessingService;

@Slf4j
@Component
@RequiredArgsConstructor
public class FileConversionListener {

    private static final String CONSUMER_GROUP = "file-conversion-group";

    private final InboxService inboxService;
    private final FileProcessingService fileProcessingService;

    @KafkaListener(topics = "${spring.kafka.topics.file-conversion}")
    @Transactional
    public void onMessage(String fileName) {
        log.info("Received message for file: {}", fileName);

        if (!inboxService.tryClaim(fileName, CONSUMER_GROUP)) {
            log.info("Message for file {} already processed, skipping", fileName);
            return;
        }

        try {
            fileProcessingService.processing(fileName);
            log.info("Successfully processed file: {}", fileName);
        } catch (Exception e) {
            log.error("Failed to process file: {}", fileName, e);
            throw new FileProcessingException("Ошибка обработки файла: " + fileName, e);
        }
    }
}

