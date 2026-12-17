package service.file.conversion.fileservice;

import io.minio.PutObjectArgs;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import io.minio.MinioClient;

import java.io.ByteArrayInputStream;

@Component
@RequiredArgsConstructor
public class UploadFile {

    private final MinioClient minioClient;

    @Value("${minio.bucket}")
    private String bucket;

    public void upload(byte[] data , String contentType , String key) throws Exception{
        ByteArrayInputStream inputStream = new ByteArrayInputStream(data);
        minioClient.putObject(
                PutObjectArgs.builder()
                        .bucket(bucket)
                        .object(key)
                        .stream(inputStream, data.length, -1)
                        .contentType(contentType)
                        .build());
    }
}
