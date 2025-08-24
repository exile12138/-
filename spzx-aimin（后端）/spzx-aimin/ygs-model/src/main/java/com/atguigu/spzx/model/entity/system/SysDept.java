package com.atguigu.spzx.model.entity.system;

import com.atguigu.spzx.model.entity.base.BaseEntity;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;

@Data
@Schema(description = "部门实体类")
public class SysDept extends BaseEntity {
    private static final long serialVersionUID = 1L;
    @Schema(description = "父节点id")
    private Long parentId;
    @Schema(description = "部门名称")
    private String name;
    @Schema(description = "排序值")
    private Integer sortValue;
    @Schema(description = "状态(0:禁止,1:正常)")
    private Integer status;
    // 下级列表
    @Schema(description = "子节点")
    private List<SysDept> children;


}
