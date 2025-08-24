import com.atguigu.spzx.file.service.FileUploadService;
import com.atguigu.spzx.model.entity.system.SysFile;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.multipart.MultipartFile;

@Component
public class UploadTest {
    @Autowired
    private FileUploadService fileUploadService;

}
