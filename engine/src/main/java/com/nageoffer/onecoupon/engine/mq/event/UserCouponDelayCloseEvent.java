package com.nageoffer.onecoupon.engine.mq.event;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserCouponDelayCloseEvent {

    private String userId;

    private String userCouponId;

    private String couponTemplateId;

    private Long delayTime;
}
