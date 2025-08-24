package com.atguigu.spzx.model.entity.system;

import com.atguigu.spzx.model.entity.base.BaseEntity;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.ToString;

import java.util.List;

@Data
@ToString
@Schema(description = "minio实体类")
public class SysMinio {
    @Schema(description = "id")
    private Integer id;
    @Schema(description = "名字")
    private String name;
    @Schema(description = "地址")
    private String url;
    @Schema(description = "父节点id")
    private Long parent_id;
    @Schema(description = "属性，0表示桶，1表示文件夹，2表示文件")
    private Integer attribute;
    @Schema(description = "排序值")
    private Integer sort_value;
    @Schema(description = "状态(0:禁止,1:正常)")
    private Integer status;
    @Schema(description = "创建时间")
    private String create_time;
    // 下级列表
    @Schema(description = "子节点")
    private List<SysMinio> children;


}
