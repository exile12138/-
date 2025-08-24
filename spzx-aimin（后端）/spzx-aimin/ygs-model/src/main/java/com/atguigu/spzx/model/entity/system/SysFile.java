package com.atguigu.spzx.model.entity.system;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;
import org.springframework.web.multipart.MultipartFile;

@Data
@ToString
@Schema(description = "file实体类")
@AllArgsConstructor
@NoArgsConstructor
public class SysFile {
    @Schema(description = "id")
    private Integer id;
    @Schema(description = "名字")
    private String name;
    @Schema(description = "地址")
    private String url;
    @Schema(description = "文件hash值")
    private String file_hash;
    @Schema(description = "所属的桶")
    private String bucket_name;
    @Schema(description = "拥有者")
    private String owner_name;
    @Schema(description = "状态(0:禁止,1:正常)")
    private Integer status;
    @Schema(description = "创建时间")
    private String create_time;
    @Schema(description = "修改时间")
    private String update_time;

}
