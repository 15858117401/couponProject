package com.nageoffer.onecoupon.engine.dao.entity;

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
@TableName("t_coupon_template_remind")
public class CouponTemplateRemindDO {

    private Long userId;

    private Long couponTemplateId;

    private Long information;

    private Long shopNumber;

    private Date startTime;
}
