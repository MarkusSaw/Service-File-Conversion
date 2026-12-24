package service.file.conversion.converters;

import service.file.conversion.dto.ExtractedFile;

import java.util.List;

public interface ZipExtractor {

    List<ExtractedFile> extract(byte[] zipContent) throws Exception;
}
