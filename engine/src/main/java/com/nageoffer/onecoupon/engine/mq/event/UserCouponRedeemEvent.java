package com.nageoffer.onecoupon.engine.mq.event;

import com.nageoffer.onecoupon.engine.dto.req.CouponTemplateRedeemReqDTO;
import com.nageoffer.onecoupon.engine.dto.resp.CouponTemplateQueryRespDTO;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserCouponRedeemEvent {

    private CouponTemplateRedeemReqDTO requestParam;

    private Integer receiveCount;

    private CouponTemplateQueryRespDTO couponTemplate;

    private String userId;
}
