import com.atguigu.spzx.file.tools.MinioTool;
import com.atguigu.spzx.model.entity.system.SysFile;
import io.minio.ListObjectsArgs;
import io.minio.MinioClient;
import io.minio.Result;
import io.minio.errors.*;
import io.minio.messages.Bucket;
import io.minio.messages.Item;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.List;

public class test123 {
    private final MinioTool minioTool=new MinioTool();
    @Test
    public void search() throws ServerException, InsufficientDataException, ErrorResponseException, IOException, NoSuchAlgorithmException, InvalidKeyException, InvalidResponseException, XmlParserException, InternalException {
        MinioClient minioClient = minioTool.createConnection("http://127.0.0.1:9000", "minioadmin", "minioadmin");
        String name="4d8e8accc192b6cd815a5425e016452926261068.png";
        boolean is=false;
        // 获取MinIO中所有桶的名称
        List<Bucket> buckets = minioClient.listBuckets();
        for (Bucket bucket : buckets) {
            is=false;
            Iterable<Result<Item>> results = minioClient.listObjects(ListObjectsArgs.builder().bucket(bucket.name()).build());
            if (results.iterator().hasNext()) {
                for (Result<Item> result : results) {
                    Item item = result.get();
                    if (item.objectName().endsWith("/")) {
                        String a = listObjectsRecursive(item, minioClient, name);
                        if (a != null) {
                            System.out.println(bucket.name()+"  http://127.0.0.1:9000/" + bucket.name() + "/" + item.objectName() + a);
                            is=true;
                            break;
                        }
                    } else {
                        if (item.objectName().equals(name)) {
                            System.out.println(bucket.name()+"  http://127.0.0.1:9000/" + bucket.name() + "/" + name);
                            is=true;
                            break;
                        }
                    }
                }
            }
            if(!is){
                System.out.println(bucket.name()+" not found");
            }
        }
        
    }
    private String listObjectsRecursive(Item items,MinioClient minioClient,String name) throws ServerException, InsufficientDataException, ErrorResponseException, IOException, NoSuchAlgorithmException, InvalidKeyException, InvalidResponseException, XmlParserException, InternalException {
        Iterable<Result<Item>> results = minioClient.listObjects(ListObjectsArgs.builder().prefix(items.objectName()).bucket("test").build());
        if (results.iterator().hasNext()) {
            for (Result<Item> result : results) {
                Item item = result.get();
//                System.out.println("Object name: " + item.objectName());
                if(name.equals(item.objectName())){
                    return item.objectName();
                }
            }
        }
        return null;
    }
}
