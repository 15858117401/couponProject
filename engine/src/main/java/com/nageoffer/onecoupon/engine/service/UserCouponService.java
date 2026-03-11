package com.nageoffer.onecoupon.engine.service;

import com.nageoffer.onecoupon.engine.dto.req.CouponTemplateRedeemReqDTO;

public interface UserCouponService {

    void redeemUserCoupon(CouponTemplateRedeemReqDTO requestParam);

    void redeemUserCouponByMQ(CouponTemplateRedeemReqDTO requestParam);
}
