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
@TableName("warehouse_out")
public class WarehouseOut {
    @TableId(type = IdType.AUTO)
    private Long id;
    private String outNo;
    private Long warehouseId;
    private String batchNo;
    private String productName;
    private Integer quantity;
    private String unit;
    private LocalDate outDate;
    private String operator;
    private String destination;
    private String remark;
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;
    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime;
}