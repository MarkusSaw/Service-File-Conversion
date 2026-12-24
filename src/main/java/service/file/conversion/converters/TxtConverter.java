package service.file.conversion.converters;

import org.springframework.stereotype.Component;

import java.io.ByteArrayOutputStream;

@Component
public class TxtConverter implements Converter {

    @Override
    public boolean supports(String fileType) {
        return "txt".equalsIgnoreCase(fileType);
    }

    @Override
    public byte[] convert(byte[] fileContent) throws Exception {
        try (ByteArrayOutputStream out = new ByteArrayOutputStream()) {
            com.aspose.pdf.Document doc = new com.aspose.pdf.Document();
            com.aspose.pdf.Page page = doc.getPages().add();
            String text = new String(fileContent, java.nio.charset.StandardCharsets.UTF_8);
            page.getParagraphs().add(new com.aspose.pdf.TextFragment(text));
            doc.save(out);
            return out.toByteArray();
        }
    }
}
