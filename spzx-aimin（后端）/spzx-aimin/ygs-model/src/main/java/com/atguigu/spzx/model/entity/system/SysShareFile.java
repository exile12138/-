package com.atguigu.spzx.model.entity.system;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.ToString;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Data
@ToString
@Schema(description = "sharefile实体类")
public class SysShareFile {
    @Schema(description = "唯一标识")
    private Long id;
    @Schema(description = "名字")
    private String name;
    @Schema(description = "地址")
    private String url;
    @Schema(description = "所属的桶")
    private String bucket_name;
    @Schema(description = "共享者")
    private String owner_name;
    @Schema(description = "有效时间(单位天)")
    private Integer duration_day=-1;
    @Schema(description = "共享开始时间")
    private Date start_time=new Date();
    @Schema(description = "访问次数")
    private Integer visited_times=0;
    @Schema(description = "可访问人数")
    private String max_times="-1";
    @Schema(description = "状态(0:禁止,1:正常)")
    private Integer status;
    @Schema(description = "可共享的部门(可以为空)")
    private List<String> dept=new ArrayList<>();
    @Schema(description = "可共享的角色(可以为空)")
    private List<String> role=new ArrayList<>();
    @Schema(description = "共享码")
    private String shareCode=null;
}
