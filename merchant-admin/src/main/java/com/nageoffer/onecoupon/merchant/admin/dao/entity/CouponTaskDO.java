package com.nageoffer.onecoupon.merchant.admin.dao.entity;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@TableName("t_coupon_task")
public class CouponTaskDO {

    private Long id;

    private Long shopNumber;

    private Long batchId;

    private String taskName;

    private String fileAddress;

    private String failFileAddress;

    private Integer sendNum;

    private String notifyType;

    private Long couponTemplateId;

    private Integer sendType;

    private Date sendTime;

    private Integer status;

    private Date completionTime;

    private Long operatorId;

    @TableField(fill = FieldFill.INSERT)
    private Date createTime;

    @TableField(fill = FieldFill.INSERT_UPDATE)
    private Date updateTime;

    @TableField(fill = FieldFill.INSERT)
    private Integer delFlag;
}
