package service.file.conversion.converters;

import java.io.ByteArrayInputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

import org.springframework.stereotype.Component;
import service.file.conversion.dto.ExtractedFile;

@Component
public class ZipConverter implements Converter, ZipExtractor {

    @Override
    public boolean supports(String fileType) {
        return "zip".equalsIgnoreCase(fileType);
    }

    @Override
    public byte[] convert(byte[] fileContent) throws Exception {
        throw new UnsupportedOperationException("ZIP Обрабатывается через exctract()");
    }

    @Override
    public List<ExtractedFile> extract(byte[] zipContent) throws Exception {
        List<ExtractedFile> result = new ArrayList<>();
        try (ZipInputStream zis = new ZipInputStream(new ByteArrayInputStream(zipContent))) {
            ZipEntry entry;
            while ((entry = zis.getNextEntry()) != null) {
                if (entry.isDirectory()) {
                    continue;
                }

                String name = entry.getName();
                int dot = name.lastIndexOf(".");
                if (dot == -1) {
                    throw new IllegalArgumentException("Файл без расширения внутри ZIP: " + name);
                }

                String type = name.substring(dot + 1).toLowerCase();
                if (!type.equals("txt") && !type.equals("png") && !type.equals("jpg")) {
                    throw new IllegalArgumentException("Неподдерживаемый тип внутри ZIP: " + name);
                }

                byte[] content = zis.readAllBytes();
                result.add(new ExtractedFile(name, type, content));
            }
        }

        return result;
    }
}


