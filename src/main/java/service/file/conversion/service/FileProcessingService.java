package service.file.conversion.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import service.file.conversion.fileservice.DownloadFile;
import service.file.conversion.fileservice.UploadFile;

import java.io.InputStream;

@RequiredArgsConstructor
@Service
public class FileProcessingService {

    private final AllConversionService conversionService;
    private final DownloadFile downloadFile;
    private final UploadFile uploadFile;

    public void processing(String fileName) throws Exception {
        String fileType = fileName.substring(fileName.lastIndexOf(".") + 1);

        try (InputStream inputStream = downloadFile.download(fileName)) {
            byte[] content = inputStream.readAllBytes();
            byte[] pdfBytes = conversionService.convert(fileType, content);

            String newKey = fileName.replace("." + fileType, ".pdf");
            uploadFile.upload(pdfBytes, "application/pdf", newKey);
        }
    }
}

