package service.file.conversion.converters;


import org.springframework.stereotype.Component;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;

@Component
public class JpgConverter implements Converter {

    @Override
    public boolean supports(String fileType) {
        return "jpg".equalsIgnoreCase(fileType);
    }

    @Override
    public byte[] convert(byte[] fileContent) throws Exception {
        try (ByteArrayOutputStream out = new ByteArrayOutputStream();
             ByteArrayInputStream in = new ByteArrayInputStream(fileContent)) {
            com.aspose.pdf.Document doc = new com.aspose.pdf.Document();
            com.aspose.pdf.Page page = doc.getPages().add();
            page.getPageInfo().getMargin().setBottom(0);
            page.getPageInfo().getMargin().setTop(0);
            page.getPageInfo().getMargin().setLeft(0);
            page.getPageInfo().getMargin().setRight(0);
            com.aspose.pdf.Image image = new com.aspose.pdf.Image();
            image.setImageStream(in);
            page.getParagraphs().add(image);
            doc.save(out);
            return out.toByteArray();
        }
    }
}
