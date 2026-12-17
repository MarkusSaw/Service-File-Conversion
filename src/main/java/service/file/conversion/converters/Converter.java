package service.file.conversion.converters;

public interface Converter {

        boolean supports (String fileType);
        byte[] convert ( byte[] fileContent)throws Exception;
    }
