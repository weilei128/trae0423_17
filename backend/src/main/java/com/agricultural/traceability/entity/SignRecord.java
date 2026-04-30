package com.agricultural.traceability.entity;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@TableName("sign_record")
public class SignRecord {
    @TableId(type = IdType.AUTO)
    private Long id;
    private String signNo;
    private Long deliveryId;
    private Long orderId;
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime signTime;
    private String signPerson;
    private String signRemark;
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;
    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime;
}