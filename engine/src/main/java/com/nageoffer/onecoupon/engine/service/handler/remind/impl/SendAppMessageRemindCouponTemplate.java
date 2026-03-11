package com.nageoffer.onecoupon.engine.service.handler.remind.impl;

import com.nageoffer.onecoupon.engine.service.handler.remind.RemindCouponTemplate;
import com.nageoffer.onecoupon.engine.service.handler.remind.dto.CouponTemplateRemindDTO;
import org.springframework.stereotype.Component;

@Component
public class SendAppMessageRemindCouponTemplate implements RemindCouponTemplate {

    @Override
    public boolean remind(CouponTemplateRemindDTO couponTemplateRemindDTO) {
        
        return true;
    }
}
