package service.file.conversion.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import service.file.conversion.converters.Converter;
import service.file.conversion.exception.NotFoundException;

import java.util.List;

@RequiredArgsConstructor
@Service
public class AllConversionService {

    private final List<Converter> converters;
    private final OnlyZipConversionService zipConversionService;

    public byte[] convert(String fileType, byte[] content) throws Exception {
        if ("zip".equalsIgnoreCase(fileType)) {
            return zipConversionService.convertZip(content);
        }
        return findConverter(fileType).convert(content);
    }

    private Converter findConverter(String fileType) {
        return converters.stream()
                .filter(c -> c.supports(fileType))
                .findFirst()
                .orElseThrow(() -> new NotFoundException("Нет конвертера для: " + fileType));
    }
}