import io.minio.GetObjectArgs;
import io.minio.MinioClient;
import io.minio.errors.*;
import org.junit.jupiter.api.Test;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;

public class downloadFile {
    @Test
    public void downFile() throws ServerException, InsufficientDataException, ErrorResponseException, IOException, NoSuchAlgorithmException, InvalidKeyException, InvalidResponseException, XmlParserException, InternalException {
        String bucketName = "test";
        //test/testfolder/786e1f3ffc05de0c86cf91d0b84dfa27368912447.png
        //1a5de5dccbb29b859180e56b8b02c10b494994650.jpg
        String url="testfolder/786e1f3ffc05de0c86cf91d0b84dfa27368912447.png";
        String fileName="786e1f3ffc05de0c86cf91d0b84dfa27368912447.png";
        // 创建一个minioClient对象
        MinioClient minioClient = createConnection("http://127.0.0.1:9000", "minioadmin", "minioadmin");
        InputStream is=minioClient.getObject(GetObjectArgs.builder()
                .bucket(bucketName)
                .object(url).build());
        OutputStream os = new FileOutputStream("E:\\view\\test\\"+fileName);

        byte[] buf = new byte[1024];
        int bytesRead;
        while ((bytesRead = is.read(buf)) != -1) {
            os.write(buf, 0, bytesRead);
        }

        is.close();
        os.close();

        System.out.println("File downloaded successfully.");

    }
    public MinioClient createConnection(String endpoint, String accessKey, String secretKey){
        MinioClient minioClient =
                MinioClient.builder()
                        .endpoint(endpoint)
                        .credentials(accessKey, secretKey).build();
        return minioClient;
    }
}
