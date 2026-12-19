package service.file.conversion.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import service.file.conversion.converters.Converter;
import service.file.conversion.dto.ExtractedFile;
import service.file.conversion.converters.ZipExtractor;
import service.file.conversion.exception.NotFoundException;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.util.List;

@RequiredArgsConstructor
@Service
public class OnlyZipConversionService {

    private final List<Converter> converters;
    private final ZipExtractor zipExtractor;

    public byte[] convertZip(byte[] zipContent) throws Exception {
        List<ExtractedFile> files = zipExtractor.extract(zipContent);

        com.aspose.pdf.Document result = new com.aspose.pdf.Document();

        for (ExtractedFile file : files) {
            Converter nested = findConverter(file.fileType());
            byte[] pdfBytes = nested.convert(file.content());

            try (ByteArrayInputStream pdfIn = new ByteArrayInputStream(pdfBytes)) {
                com.aspose.pdf.Document nestedDoc = new com.aspose.pdf.Document(pdfIn);
                result.getPages().add(nestedDoc.getPages());
            }
        }

        try (ByteArrayOutputStream out = new ByteArrayOutputStream()) {
            result.save(out);
            return out.toByteArray();
        }
    }

    private Converter findConverter(String fileType) {
        return converters.stream()
                .filter(c -> c.supports(fileType))
                .findFirst()
                .orElseThrow(() -> new NotFoundException("Нет конвертера для: " + fileType));
    }
}