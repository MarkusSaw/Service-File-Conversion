package service.file.conversion.dto;

public record ExtractedFile(String fileName, String fileType, byte[] content) {
}
