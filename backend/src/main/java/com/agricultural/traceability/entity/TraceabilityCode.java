package com.agricultural.traceability.entity;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@TableName("traceability_code")
public class TraceabilityCode {
    @TableId(type = IdType.AUTO)
    private Long id;
    private String code;
    private String batchNo;
    private Long archiveId;
    private Long detectionId;
    private String productName;
    private Integer quantity;
    private String unit;
    private String qrCodeUrl;
    private Integer status;
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime generateTime;
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;
    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime;
}