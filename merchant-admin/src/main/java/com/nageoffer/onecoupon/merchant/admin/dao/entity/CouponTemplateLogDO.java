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
@TableName("t_coupon_template_log")
public class CouponTemplateLogDO {

    private Long id;

    private Long shopNumber;

    private String couponTemplateId;

    private String operatorId;

    private String operationLog;

    private String originalData;

    private String modifiedData;

    @TableField(fill = FieldFill.INSERT)
    private Date createTime;
}
