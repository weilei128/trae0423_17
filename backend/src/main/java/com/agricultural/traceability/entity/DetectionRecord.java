package com.agricultural.traceability.entity;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@TableName("detection_record")
public class DetectionRecord {
    @TableId(type = IdType.AUTO)
    private Long id;
    private String detectionNo;
    private Long archiveId;
    private String batchNo;
    private LocalDate detectionDate;
    private String detectionOrg;
    private String detectionItems;
    private Integer result;
    private String reportUrl;
    private String remark;
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;
    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime;
}